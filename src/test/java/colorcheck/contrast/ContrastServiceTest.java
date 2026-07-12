package colorcheck.contrast;

import colorcheck.color.RgbColor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("ContrastService – WCAG-Kontrast")
class ContrastServiceTest {

    private final ContrastService service = new ContrastService();
    private final RgbColor white = new RgbColor(255, 255, 255);
    private final RgbColor black = new RgbColor(0, 0, 0);

    @Test
    @DisplayName("Leuchtdichte von Weiß ist 1,0")
    void luminanceWhite() {
        assertEquals(1.0, service.relativeLuminance(white), 1e-9);
    }

    @Test
    @DisplayName("Leuchtdichte von Schwarz ist 0,0")
    void luminanceBlack() {
        assertEquals(0.0, service.relativeLuminance(black), 1e-9);
    }

    @Test
    @DisplayName("Schwarz auf Weiß ergibt das Maximum 21:1")
    void blackOnWhite() {
        assertEquals(21.0, service.contrastRatio(black, white), 0.01);
    }

    @Test
    @DisplayName("Gleiche Farben ergeben 1:1")
    void identicalColors() {
        assertEquals(1.0, service.contrastRatio(white, white), 1e-9);
    }

    @Test
    @DisplayName("Das Kontrastverhältnis ist symmetrisch")
    void symmetric() {
        assertEquals(service.contrastRatio(black, white),
                service.contrastRatio(white, black), 1e-12);
    }

    @Test
    @DisplayName("Blau auf Weiß ergibt rund 8,59:1")
    void blueOnWhite() {
        assertEquals(8.59, service.contrastRatio(new RgbColor(0, 0, 255), white), 0.02);
    }

    @Test
    @DisplayName("Rot auf Weiß ergibt rund 4,0:1")
    void redOnWhite() {
        assertEquals(4.0, service.contrastRatio(new RgbColor(255, 0, 0), white), 0.02);
    }

    @Test
    @DisplayName("Schwarz auf Weiß besteht alle Stufen")
    void evaluateAllPass() {
        ContrastResult r = service.evaluate(black, white);
        assertTrue(r.aaNormal());
        assertTrue(r.aaLarge());
        assertTrue(r.aaaNormal());
        assertTrue(r.aaaLarge());
    }

    @Test
    @DisplayName("Rot auf Weiß (~4,0) besteht nur AA für großen Text")
    void evaluateRedOnWhite() {
        ContrastResult r = service.evaluate(new RgbColor(255, 0, 0), white);
        assertTrue(r.aaLarge());
        assertFalse(r.aaNormal());
        assertFalse(r.aaaLarge());
        assertFalse(r.aaaNormal());
    }

    @Test
    @DisplayName("Grün auf Weiß (~1,37) besteht keine Stufe")
    void evaluateGreenOnWhite() {
        ContrastResult r = service.evaluate(new RgbColor(0, 255, 0), white);
        assertFalse(r.aaLarge());
        assertFalse(r.aaNormal());
        assertFalse(r.aaaLarge());
        assertFalse(r.aaaNormal());
    }
}
