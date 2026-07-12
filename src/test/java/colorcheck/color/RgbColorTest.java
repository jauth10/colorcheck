package colorcheck.color;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("RgbColor – Hex-Parsing")
class RgbColorTest {

    @Test
    @DisplayName("#000000 ergibt (0,0,0)")
    void parsesBlack() {
        assertEquals(new RgbColor(0, 0, 0), RgbColor.fromHex("#000000"));
    }

    @Test
    @DisplayName("#FFFFFF ergibt (255,255,255)")
    void parsesWhite() {
        assertEquals(new RgbColor(255, 255, 255), RgbColor.fromHex("#FFFFFF"));
    }

    @Test
    @DisplayName("Parsing ist unabhängig von Groß-/Kleinschreibung")
    void parsesCaseInsensitive() {
        assertEquals(new RgbColor(255, 0, 0), RgbColor.fromHex("#ff0000"));
    }

    @Test
    @DisplayName("Kurzform #RGB wird korrekt expandiert")
    void parsesShorthand() {
        assertEquals(new RgbColor(255, 255, 255), RgbColor.fromHex("#fff"));
        assertEquals(new RgbColor(17, 34, 51), RgbColor.fromHex("#123"));
    }

    @Test
    @DisplayName("Hex ohne # wird akzeptiert")
    void parsesWithoutHash() {
        assertEquals(new RgbColor(18, 52, 86), RgbColor.fromHex("123456"));
    }

    @Test
    @DisplayName("toHex erzeugt die ursprüngliche Darstellung")
    void toHexRoundTrips() {
        assertEquals("#1A2B3C", RgbColor.fromHex("#1a2b3c").toHex());
    }

    @Test
    @DisplayName("null löst eine ColorParseException aus")
    void rejectsNull() {
        assertThrows(ColorParseException.class, () -> RgbColor.fromHex(null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "#12345", "#GGGGGG", "#1234567", "xyz", "12 34 56"})
    @DisplayName("Ungültige Werte lösen eine ColorParseException aus")
    void rejectsInvalid(String invalid) {
        assertThrows(ColorParseException.class, () -> RgbColor.fromHex(invalid));
    }

    @Test
    @DisplayName("Kanalwerte außerhalb 0..255 sind unzulässig")
    void rejectsOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new RgbColor(256, 0, 0));
    }
}
