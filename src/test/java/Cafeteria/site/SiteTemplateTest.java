package Cafeteria.site;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import Cafeteria.support.IntegrationTestSupport;
import Cafeteria.tenant.Role;
import Cafeteria.tenant.Tenant;
import jakarta.servlet.http.Cookie;

class SiteTemplateTest extends IntegrationTestSupport {

    Tenant tenant;
    Cookie owner;
    Cookie editor;

    @BeforeEach
    void fixtures() throws Exception {
        tenant = tenant("plantilla");
        tenant.setPublished(true);
        tenant = tenants.save(tenant);
        member("owner@plantilla.test", tenant, Role.OWNER, true);
        member("editor@plantilla.test", tenant, Role.EDITOR, true);
        owner = login("owner@plantilla.test");
        editor = login("editor@plantilla.test");
    }

    private MockHttpServletRequestBuilder write(Cookie session, String json) throws Exception {
        return withXsrf(put("/api/v1/admin/site").cookie(session), newXsrf()).contentType(MediaType.APPLICATION_JSON).content(json);
    }

    private String settings(String extra) {
        long version = tenants.findById(tenant.getId()).orElseThrow().getVersion();
        return ("{\"name\":\"Café Plantilla\",\"currency\":\"UYU\",\"locale\":\"es-UY\",\"timezone\":\"America/Montevideo\","
                + "\"primaryColor\":\"#AABBCC\",\"accentColor\":\"#112233\",\"version\":%d%s}").formatted(version, extra);
    }

    @Test
    void unNegocioNuevoUsaLaPlantillaTerrazaEnElAdminYEnElSitioPublico() throws Exception {
        mvc.perform(get("/api/v1/admin/site").cookie(owner)).andExpect(jsonPath("$.template").value("terraza"));
        mvc.perform(get("/api/v1/public/sites/plantilla")).andExpect(status().isOk())
                .andExpect(jsonPath("$.template").value("terraza"));
    }

    @Test
    void laPlantillaElegidaSeGuardaYLlegaAlSitioPublico() throws Exception {
        for (String template : new String[] { "nocturna", "fresca", "editorial", "terraza" }) {
            mvc.perform(write(owner, settings(",\"template\":\"" + template + "\"")))
                    .andExpect(status().isOk()).andExpect(jsonPath("$.template").value(template));
            mvc.perform(get("/api/v1/public/sites/plantilla")).andExpect(jsonPath("$.template").value(template));
            assertThat(tenants.findById(tenant.getId()).orElseThrow().getTemplate()).isEqualTo(template);
        }
    }

    @Test
    void unClienteAntiguoSinElCampoNoCambiaLaPlantilla() throws Exception {
        mvc.perform(write(owner, settings(",\"template\":\"nocturna\""))).andExpect(status().isOk());
        mvc.perform(write(owner, settings(""))).andExpect(status().isOk()).andExpect(jsonPath("$.template").value("nocturna"));
        mvc.perform(get("/api/v1/public/sites/plantilla")).andExpect(jsonPath("$.template").value("nocturna"));
    }

    @Test
    void unaPlantillaDesconocidaSeRechazaConElCampoEnElError() throws Exception {
        mvc.perform(write(owner, settings(",\"template\":\"neon\"")))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.fieldErrors[*].field", hasItem("template")));
        mvc.perform(write(owner, settings(",\"template\":\"\"")))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.fieldErrors[*].field", hasItem("template")));
        assertThat(tenants.findById(tenant.getId()).orElseThrow().getTemplate()).isEqualTo("terraza");
    }

    @Test
    void elEditorNoPuedeCambiarLaPlantilla() throws Exception {
        mvc.perform(write(editor, settings(",\"template\":\"fresca\""))).andExpect(status().isForbidden());
    }
}
