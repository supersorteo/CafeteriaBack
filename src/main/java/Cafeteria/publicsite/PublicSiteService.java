package Cafeteria.publicsite;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Cafeteria.catalog.Category;
import Cafeteria.catalog.CategoryRepository;
import Cafeteria.catalog.MenuItem;
import Cafeteria.catalog.MenuItemRepository;
import Cafeteria.media.MediaAsset;
import Cafeteria.media.MediaService;
import Cafeteria.publicsite.PublicSiteDtos.About;
import Cafeteria.publicsite.PublicSiteDtos.Contact;
import Cafeteria.publicsite.PublicSiteDtos.GalleryItem;
import Cafeteria.publicsite.PublicSiteDtos.Hero;
import Cafeteria.publicsite.PublicSiteDtos.Highlight;
import Cafeteria.publicsite.PublicSiteDtos.Reservation;
import Cafeteria.publicsite.PublicSiteDtos.Space;
import Cafeteria.publicsite.PublicSiteDtos.Stat;
import Cafeteria.publicsite.PublicSiteDtos.Item;
import Cafeteria.publicsite.PublicSiteDtos.PublicCategory;
import Cafeteria.publicsite.PublicSiteDtos.PublicSite;
import Cafeteria.publicsite.PublicSiteDtos.Theme;
import Cafeteria.plan.Entitlements;
import Cafeteria.shared.ApiException;
import Cafeteria.site.SiteSpace;
import Cafeteria.site.SiteSpaceRepository;
import Cafeteria.site.SiteImage;
import Cafeteria.site.SiteImageRepository;
import Cafeteria.site.SiteStatRepository;
import Cafeteria.tenant.Tenant;
import Cafeteria.tenant.TenantRepository;

@Service
public class PublicSiteService {

    private final TenantRepository tenants;
    private final CategoryRepository categories;
    private final MenuItemRepository items;
    private final SiteImageRepository siteImages;
    private final SiteStatRepository siteStats;
    private final SiteSpaceRepository siteSpaces;
    private final MediaService media;
    private final Entitlements entitlements;
    private final Cafeteria.catalog.IngredientService ingredients;
    private final Cafeteria.coupon.CouponService coupons;

    public PublicSiteService(TenantRepository tenants, CategoryRepository categories, MenuItemRepository items,
            SiteImageRepository siteImages, SiteStatRepository siteStats, SiteSpaceRepository siteSpaces,
            MediaService media, Entitlements entitlements, Cafeteria.catalog.IngredientService ingredients,
            Cafeteria.coupon.CouponService coupons) {
        this.entitlements = entitlements;
        this.ingredients = ingredients;
        this.coupons = coupons;
        this.tenants = tenants;
        this.categories = categories;
        this.items = items;
        this.siteImages = siteImages;
        this.siteStats = siteStats;
        this.siteSpaces = siteSpaces;
        this.media = media;
    }

    private static Theme theme(Tenant t, boolean fullBranding) {
        if (!fullBranding) {
            return new Theme(t.getPrimaryColor(), t.getAccentColor(), null, null, null, null, null, null, null, null);
        }
        return new Theme(t.getPrimaryColor(), t.getAccentColor(), t.getBusinessTitleColor(), t.getBackgroundColor(),
                t.getFooterColor(), t.getHeadingColor(), t.getParagraphColor(), t.getWhatsappColor(), t.getMarqueeColor(),
                t.getFontFamily());
    }

    private static List<MenuItem> withinPlan(List<MenuItem> rows, int max) {
        if (rows.size() <= max) {
            return rows;
        }
        java.util.Set<UUID> kept = rows.stream().sorted(java.util.Comparator.comparing(MenuItem::getCreatedAt)
                .thenComparing(MenuItem::getId)).limit(max).map(MenuItem::getId).collect(java.util.stream.Collectors.toSet());
        return rows.stream().filter(row -> kept.contains(row.getId())).toList();
    }

    @Transactional(readOnly = true)
    public PublicSite get(String slug) {
        Tenant tenant = tenants.findBySlug(slug).filter(Tenant::isPublished).filter(t -> t.getSuspendedAt() == null)
                .orElseThrow(() -> ApiException.notFound("Sitio no encontrado"));
        Cafeteria.plan.PlanService.Status planStatus = Cafeteria.plan.PlanService.planOf(tenant).status();
        if (planStatus == Cafeteria.plan.PlanService.Status.ARCHIVED) {
            throw ApiException.notFound("Sitio no encontrado");
        }
        if (planStatus == Cafeteria.plan.PlanService.Status.EXPIRED) {
            throw new ApiException(org.springframework.http.HttpStatus.GONE, "site_paused", "Este sitio está en pausa");
        }
        UUID tenantId = tenant.getId();

        List<Category> categoryRows = categories.findByTenantIdOrderBySortOrderAscIdAsc(tenantId);
        Entitlements.Limits limits = entitlements.limitsOf(tenant);
        List<MenuItem> itemRows = withinPlan(items.findByTenantIdAndActiveTrueOrderBySortOrderAscIdAsc(tenantId),
                limits.maxMenuItems());
        List<SiteImage> imageRows = siteImages.findByTenantIdOrderBySlotAscPositionAsc(tenantId);

        List<SiteSpace> spaceRows = siteSpaces.findByTenantIdOrderByPositionAsc(tenantId);

        List<UUID> mediaIds = Stream.of(itemRows.stream().map(MenuItem::getImageId),
                imageRows.stream().map(SiteImage::getMediaId), spaceRows.stream().map(SiteSpace::getMediaId))
                .flatMap(s -> s).filter(java.util.Objects::nonNull).distinct().toList();
        Map<UUID, String> urls = new HashMap<>();
        for (MediaAsset asset : media.byIds(tenantId, mediaIds).values()) {
            urls.put(asset.getId(), asset.getPublicUrl());
        }

        Map<UUID, List<Cafeteria.catalog.IngredientService.IngredientRef>> ingredientsByItem = ingredients.forItems(tenantId,
                itemRows.stream().map(MenuItem::getId).toList());
        Map<UUID, List<Item>> itemsByCategory = new LinkedHashMap<>();
        for (MenuItem item : itemRows) {
            List<String> names = ingredientsByItem.getOrDefault(item.getId(), List.of()).stream()
                    .map(Cafeteria.catalog.IngredientService.IngredientRef::name).toList();
            itemsByCategory.computeIfAbsent(item.getCategoryId(), k -> new ArrayList<>()).add(new Item(item.getId(),
                    item.getName(), item.getDescription(), item.getPrice(), item.getTag(), urls.get(item.getImageId()), names));
        }
        List<PublicCategory> publicCategories = categoryRows.stream()
                .map(c -> new PublicCategory(c.getId(), c.getName(), itemsByCategory.getOrDefault(c.getId(), List.of())))
                .toList();

        String heroUrl = null;
        String logoUrl = null;
        List<String> aboutUrls = new ArrayList<>();
        List<GalleryItem> gallery = new ArrayList<>();
        for (SiteImage row : imageRows) {
            String url = urls.get(row.getMediaId());
            if (url == null) {
                continue;
            }
            switch (row.getSlot()) {
                case HERO -> heroUrl = url;
                case LOGO -> logoUrl = url;
                case ABOUT -> aboutUrls.add(url);
                case GALLERY -> gallery.add(new GalleryItem(url, row.getAlt()));
            }
        }

        List<Space> spaces = spaceRows.stream()
                .map(sp -> new Space(sp.getName(), sp.getDescription(), urls.get(sp.getMediaId()), sp.isBookable()))
                .toList();

        return new PublicSite(tenant.getSlug(), tenant.getName(), tenant.getDescriptor(), tenant.getTagline(),
                tenant.getFooterText(), tenant.getCurrency(), tenant.getLocale(), tenant.getTimezone(),
                theme(tenant, limits.fullBranding()),
                new Contact(tenant.getWhatsappNumber(), tenant.getPhone(), tenant.getEmail(), tenant.getAddress(),
                        tenant.getSchedule()),
                new Hero(tenant.getHeroTitle(), tenant.getHeroDescription(), tenant.getHeroCaption(), heroUrl),
                new About(tenant.getAboutTitle(), tenant.getAboutText(), aboutUrls), gallery,
                List.copyOf(tenant.getMarqueeItems()),
                siteStats.findByTenantIdOrderByPositionAsc(tenantId).stream()
                        .map(st -> new Stat(st.getLabel(), st.getValue())).toList(),
                spaces.stream().map(sp -> new Highlight(sp.name(), sp.description())).toList(),
                new Reservation(spaces.stream().filter(Space::bookable).map(Space::name).toList(),
                        List.copyOf(tenant.getPartySizes())),
                publicCategories, logoUrl, spaces,
                !planStatus.locked(),
                coupons.publicCoupons(tenant, limits), tenant.getTemplate());
    }
}
