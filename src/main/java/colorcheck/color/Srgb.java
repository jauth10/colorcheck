package colorcheck.color;

public final class Srgb {

    private Srgb() {
    }

    public static double toLinear(double channel) {
        return channel <= 0.04045
                ? channel / 12.92
                : Math.pow((channel + 0.055) / 1.055, 2.4);
    }

    public static double fromLinear(double linear) {
        double c = clamp01(linear);
        return c <= 0.0031308
                ? c * 12.92
                : 1.055 * Math.pow(c, 1.0 / 2.4) - 0.055;
    }

    public static double clamp01(double value) {
        if (value < 0.0) {
            return 0.0;
        }
        if (value > 1.0) {
            return 1.0;
        }
        return value;
    }
}
