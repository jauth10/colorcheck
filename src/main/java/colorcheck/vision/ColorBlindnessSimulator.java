package colorcheck.vision;

import colorcheck.color.RgbColor;
import colorcheck.color.Srgb;

public class ColorBlindnessSimulator {

    public RgbColor simulate(RgbColor color, ColorVisionDeficiency type) {
        double[] lin = {
                Srgb.toLinear(color.r() / 255.0),
                Srgb.toLinear(color.g() / 255.0),
                Srgb.toLinear(color.b() / 255.0)
        };
        double[][] m = type.matrix();
        int r = toChannel(m[0][0] * lin[0] + m[0][1] * lin[1] + m[0][2] * lin[2]);
        int g = toChannel(m[1][0] * lin[0] + m[1][1] * lin[1] + m[1][2] * lin[2]);
        int b = toChannel(m[2][0] * lin[0] + m[2][1] * lin[1] + m[2][2] * lin[2]);
        return new RgbColor(r, g, b);
    }

    private static int toChannel(double linear) {
        long value = Math.round(Srgb.fromLinear(linear) * 255.0);
        return (int) Math.max(0, Math.min(255, value));
    }
}
