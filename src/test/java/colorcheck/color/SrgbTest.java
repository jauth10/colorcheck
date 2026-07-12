package colorcheck.color;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Srgb – Linearisierung und Clamping")
class SrgbTest {

    // --- toLinear ---

    @Test
    @DisplayName("0.0 (Schwarz) bleibt 0.0")
    void toLinearBlack() {
        assertEquals(0.0, Srgb.toLinear(0.0), 1e-12);
    }

    @Test
    @DisplayName("1.0 (Weiß) bleibt 1.0")
    void toLinearWhite() {
        assertEquals(1.0, Srgb.toLinear(1.0), 1e-9);
    }

    @Test
    @DisplayName("Linearer Bereich (≤ 0.04045): Division durch 12,92")
    void toLinearLowEnd() {
        // 0.04045 / 12.92 = 0.003130804...
        assertEquals(0.04045 / 12.92, Srgb.toLinear(0.04045), 1e-10);
    }

    @Test
    @DisplayName("Gamma-Bereich (> 0.04045): Potenzfunktion")
    void toLinearHighEnd() {
        double expected = Math.pow((0.5 + 0.055) / 1.055, 2.4);
        assertEquals(expected, Srgb.toLinear(0.5), 1e-10);
    }

    @Test
    @DisplayName("toLinear und fromLinear sind Umkehrfunktionen")
    void roundTrip() {
        for (double v : new double[]{0.0, 0.01, 0.1, 0.5, 0.9, 1.0}) {
            assertEquals(v, Srgb.fromLinear(Srgb.toLinear(v)), 1e-9,
                    "Rundreise fehlgeschlagen für " + v);
        }
    }

    // --- fromLinear ---

    @Test
    @DisplayName("0.0 ergibt 0.0")
    void fromLinearBlack() {
        assertEquals(0.0, Srgb.fromLinear(0.0), 1e-12);
    }

    @Test
    @DisplayName("1.0 ergibt 1.0")
    void fromLinearWhite() {
        assertEquals(1.0, Srgb.fromLinear(1.0), 1e-9);
    }

    @Test
    @DisplayName("Werte > 1.0 werden auf 1.0 geclampt")
    void fromLinearClampsAboveOne() {
        assertEquals(Srgb.fromLinear(1.0), Srgb.fromLinear(1.5), 1e-12);
        assertEquals(Srgb.fromLinear(1.0), Srgb.fromLinear(Double.MAX_VALUE), 1e-12);
    }

    @Test
    @DisplayName("Werte < 0.0 werden auf 0.0 geclampt")
    void fromLinearClampsBelowZero() {
        assertEquals(Srgb.fromLinear(0.0), Srgb.fromLinear(-0.5), 1e-12);
        assertEquals(Srgb.fromLinear(0.0), Srgb.fromLinear(-Double.MAX_VALUE), 1e-12);
    }

    // --- clamp01 ---

    @Test
    @DisplayName("clamp01 lässt Werte in [0,1] unverändert")
    void clampInRange() {
        assertEquals(0.0, Srgb.clamp01(0.0), 1e-12);
        assertEquals(0.5, Srgb.clamp01(0.5), 1e-12);
        assertEquals(1.0, Srgb.clamp01(1.0), 1e-12);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.001, -1.0, -100.0})
    @DisplayName("clamp01 klemmt negative Werte auf 0.0")
    void clampBelowZero(double value) {
        assertEquals(0.0, Srgb.clamp01(value), 1e-12);
    }

    @ParameterizedTest
    @ValueSource(doubles = {1.001, 2.0, 100.0})
    @DisplayName("clamp01 klemmt Werte > 1.0 auf 1.0")
    void clampAboveOne(double value) {
        assertEquals(1.0, Srgb.clamp01(value), 1e-12);
    }
}
