package colorcheck.vision;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("ColorVisionDeficiency – Matrizen")
class ColorVisionDeficiencyTest {

    @ParameterizedTest
    @EnumSource(ColorVisionDeficiency.class)
    @DisplayName("Jede Matrixzeile summiert sich zu ~1 (neutrale Farben bleiben erhalten)")
    void rowsSumToOne(ColorVisionDeficiency type) {
        for (double[] row : type.matrix()) {
            assertEquals(1.0, row[0] + row[1] + row[2], 1e-3);
        }
    }
}
