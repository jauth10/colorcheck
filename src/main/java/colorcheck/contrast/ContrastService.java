package colorcheck.contrast;

import colorcheck.color.RgbColor;

public class ContrastService {

    private static final double AA_NORMAL = 4.5;
    private static final double AA_LARGE = 3.0;
    private static final double AAA_NORMAL = 7.0;
    private static final double AAA_LARGE = 4.5;

    public double relativeLuminance(RgbColor color) {
        double r = linearize(color.r());
        double g = linearize(color.g());
        double b = linearize(color.b());
        return 0.2126 * r + 0.7152 * g + 0.0722 * b;
    }

    public double contrastRatio(RgbColor a, RgbColor b) {
        double la = relativeLuminance(a);
        double lb = relativeLuminance(b);
        double lighter = Math.max(la, lb);
        double darker = Math.min(la, lb);
        return (lighter + 0.05) / (darker + 0.05);
    }

    public ContrastResult evaluate(RgbColor foreground, RgbColor background) {
        double ratio = contrastRatio(foreground, background);
        return new ContrastResult(
                ratio,
                ratio >= AA_NORMAL,
                ratio >= AA_LARGE,
                ratio >= AAA_NORMAL,
                ratio >= AAA_LARGE);
    }

    // WCAG 2.1 verwendet die Schwelle 0.03928 fuer die Linearisierung.
    private static double linearize(int channel8bit) {
        double c = channel8bit / 255.0;
        return c <= 0.03928 ? c / 12.92 : Math.pow((c + 0.055) / 1.055, 2.4);
    }
}
