package colorcheck.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@DisplayName("SimulationController – Web-Ebene")
class SimulationControllerTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    private byte[] samplePng() throws Exception {
        BufferedImage image = new BufferedImage(2, 2, BufferedImage.TYPE_INT_RGB);
        image.setRGB(0, 0, 0xFF0000);
        image.setRGB(1, 1, 0x00FF00);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }

    @Test
    @DisplayName("GET /simulation zeigt das Formular")
    void showsForm() throws Exception {
        mvc.perform(get("/simulation"))
                .andExpect(status().isOk())
                .andExpect(view().name("simulation"));
    }

    @Test
    @DisplayName("POST mit gültigem Bild liefert Simulationen")
    void returnsSimulations() throws Exception {
        MockMultipartFile file =
                new MockMultipartFile("image", "test.png", "image/png", samplePng());
        mvc.perform(multipart("/simulation").file(file))
                .andExpect(status().isOk())
                .andExpect(view().name("simulation"))
                .andExpect(model().attributeExists("result"))
                .andExpect(model().attributeDoesNotExist("error"));
    }

    @Test
    @DisplayName("POST mit leerer Datei zeigt einen Fehler")
    void showsErrorOnEmpty() throws Exception {
        MockMultipartFile file =
                new MockMultipartFile("image", "empty.png", "image/png", new byte[0]);
        mvc.perform(multipart("/simulation").file(file))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("error"))
                .andExpect(model().attributeDoesNotExist("result"));
    }
}
