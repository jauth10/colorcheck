package colorcheck.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@DisplayName("ContrastController – Web-Ebene")
class ContrastControllerTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    @DisplayName("GET / zeigt das Formular")
    void showsForm() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("contrast"))
                .andExpect(model().attributeExists("form"));
    }

    @Test
    @DisplayName("POST mit gültigen Farben liefert ein Ergebnis")
    void returnsResult() throws Exception {
        mvc.perform(post("/contrast")
                        .param("foreground", "#000000")
                        .param("background", "#ffffff"))
                .andExpect(status().isOk())
                .andExpect(view().name("contrast"))
                .andExpect(model().attributeExists("result"))
                .andExpect(model().attributeDoesNotExist("error"));
    }

    @Test
    @DisplayName("POST mit ungültiger Farbe zeigt einen Fehler")
    void showsErrorOnInvalid() throws Exception {
        mvc.perform(post("/contrast")
                        .param("foreground", "nope")
                        .param("background", "#ffffff"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("error"))
                .andExpect(model().attributeDoesNotExist("result"));
    }
}
