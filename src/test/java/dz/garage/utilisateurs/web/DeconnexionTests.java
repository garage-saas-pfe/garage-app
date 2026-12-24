package dz.garage.utilisateurs.web;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.endsWith;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev") // fournit le compte admin@garage.dz (DonneesDeTest)
class DeconnexionTests {

    @Autowired
    private MockMvc mvc;

    private MockHttpSession session;

    @BeforeEach
    void seConnecter() throws Exception {
        session = (MockHttpSession) mvc.perform(formLogin("/connexion")
                        .user("email", "admin@garage.dz")
                        .password("motDePasse", "garage123"))
                .andExpect(authenticated())
                .andReturn().getRequest().getSession(false);
    }

    @Test
    void leBoutonEstVisibleUneFoisConnecte() throws Exception {
        mvc.perform(get("/").session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Se déconnecter")))
                .andExpect(content().string(containsString("action=\"/deconnexion\"")))
                .andExpect(content().string(containsString("name=\"_csrf\"")))
                .andExpect(header().string("Cache-Control", containsString("no-store")));
    }

    @Test
    void laDeconnexionInvalideLaSessionEtSupprimeLeCookie() throws Exception {
        mvc.perform(post("/deconnexion").session(session).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/connexion?logout"))
                .andExpect(cookie().maxAge("JSESSIONID", 0))
                .andExpect(unauthenticated());

        assertTrue(session.isInvalid());
    }

    @Test
    void laPageDeConnexionAfficheLaConfirmation() throws Exception {
        mvc.perform(get("/connexion?logout"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Vous êtes déconnecté.")));
    }

    @Test
    void lesPagesProtegeesSontInaccessiblesApresDeconnexion() throws Exception {
        mvc.perform(post("/deconnexion").session(session).with(csrf()));

        for (String page : new String[] {"/", "/accueil/heure"}) {
            mvc.perform(get(page).session(session))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(header().string("Location", endsWith("/connexion")));
        }
    }

    @Test
    void sansJetonCsrfLaDeconnexionEstRefusee() throws Exception {
        mvc.perform(post("/deconnexion").session(session))
                .andExpect(status().isForbidden());

        assertFalse(session.isInvalid());
    }

    @Test
    void unGetNeDeconnectePas() throws Exception {
        mvc.perform(get("/deconnexion").session(session));

        assertFalse(session.isInvalid());
    }
}