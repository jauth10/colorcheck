package colorcheck.vision;

import colorcheck.color.RgbColor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("ColorBlindnessSimulator – Pixeltransformation")
class ColorBlindnessSimulatorTest {

    private final ColorBlindnessSimulator simulator = new ColorBlindnessSimulator();

    @ParameterizedTest
    @EnumSource(ColorVisionDeficiency.class)
    @DisplayName("Neutrales Grau bleibt neutral")
    void greyStaysNeutral(ColorVisionDeficiency type) {
        RgbColor result = simulator.simulate(new RgbColor(128, 128, 128), type);
        assertTrue(Math.abs(result.r() - result.g()) <= 1);
        assertTrue(Math.abs(result.g() - result.b()) <= 1);
    }

    @ParameterizedTest
    @EnumSource(ColorVisionDeficiency.class)
    @DisplayName("Schwarz bleibt schwarz")
    void blackStaysBlack(ColorVisionDeficiency type) {
        assertEquals(new RgbColor(0, 0, 0), simulator.simulate(new RgbColor(0, 0, 0), type));
    }

    @ParameterizedTest
    @EnumSource(ColorVisionDeficiency.class)
    @DisplayName("Weiß bleibt nahezu weiß")
    void whiteStaysWhite(ColorVisionDeficiency type) {
        RgbColor result = simulator.simulate(new RgbColor(255, 255, 255), type);
        assertTrue(result.r() >= 254 && result.g() >= 254 && result.b() >= 254);
    }

    @ParameterizedTest
    @EnumSource(ColorVisionDeficiency.class)
    @DisplayName("Die Transformation ist deterministisch")
    void deterministic(ColorVisionDeficiency type) {
        RgbColor input = new RgbColor(200, 40, 90);
        assertEquals(simulator.simulate(input, type), simulator.simulate(input, type));
    }
}
