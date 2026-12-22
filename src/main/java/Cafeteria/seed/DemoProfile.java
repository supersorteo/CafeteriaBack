package Cafeteria.seed;

import java.util.List;
import java.util.Map;

import Cafeteria.seed.DemoSiteBuilder.Section;

public record DemoProfile(
        String slug,
        String name,
        String template,
        String descriptor,
        String tagline,
        String heroTitle,
        String heroDescription,
        String heroCaption,
        String aboutTitle,
        String aboutText,
        String footerText,
        String address,
        String schedule,
        List<String> marquee,
        List<Stat> stats,
        List<Space> spaces,
        String heroImage,
        List<String> aboutImages,
        List<Gallery> gallery,
        List<Section> menu,
        Map<String, List<String>> menuImages,
        Map<String, List<String>> ingredients,
        List<CouponSeed> coupons) {

    public record Stat(String label, int value) {}

    public record Space(String name, String description, String image, boolean bookable) {}

    public record Gallery(String image, String alt) {}

    public record CouponSeed(String code, String type, String title, String benefit, String weekdays, String from,
            String to, Integer max, boolean featured) {}
}
