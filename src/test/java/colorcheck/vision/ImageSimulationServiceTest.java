package colorcheck.vision;

import colorcheck.color.RgbColor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("ImageSimulationService – Bildverarbeitung")
class ImageSimulationServiceTest {

    private final ImageSimulationService service =
            new ImageSimulationService(new ColorBlindnessSimulator());

    @Test
    @DisplayName("Die Bildabmessungen bleiben erhalten")
    void preservesDimensions() {
        BufferedImage source = new BufferedImage(5, 3, BufferedImage.TYPE_INT_RGB);
        BufferedImage result = service.simulate(source, ColorVisionDeficiency.DEUTERANOPIA);
        assertEquals(5, result.getWidth());
        assertEquals(3, result.getHeight());
    }

    @Test
    @DisplayName("Eine einfarbige Fläche bleibt einfarbig und entspricht der Pixeltransformation")
    void uniformColorStaysUniform() {
        BufferedImage source = new BufferedImage(4, 4, BufferedImage.TYPE_INT_RGB);
        int red = 255 << 16;
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                source.setRGB(x, y, red);
            }
        }
        BufferedImage result = service.simulate(source, ColorVisionDeficiency.PROTANOPIA);

        RgbColor expected = new ColorBlindnessSimulator()
                .simulate(new RgbColor(255, 0, 0), ColorVisionDeficiency.PROTANOPIA);
        int expectedRgb = (expected.r() << 16) | (expected.g() << 8) | expected.b();

        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                assertEquals(expectedRgb, result.getRGB(x, y) & 0xFFFFFF);
            }
        }
    }
}
