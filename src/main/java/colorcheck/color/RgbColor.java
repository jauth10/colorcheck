package colorcheck.color;

public record RgbColor(int r, int g, int b) {

    public RgbColor {
        requireChannel(r);
        requireChannel(g);
        requireChannel(b);
    }

    public static RgbColor fromHex(String hex) {
        if (hex == null) {
            throw new ColorParseException("Farbwert darf nicht null sein");
        }
        String value = hex.trim();
        if (value.startsWith("#")) {
            value = value.substring(1);
        }
        if (value.length() == 3) {
            value = expandShorthand(value);
        }
        if (!value.matches("[0-9a-fA-F]{6}")) {
            throw new ColorParseException("Ungültiger Farbwert: " + hex);
        }
        return new RgbColor(
                Integer.parseInt(value.substring(0, 2), 16),
                Integer.parseInt(value.substring(2, 4), 16),
                Integer.parseInt(value.substring(4, 6), 16));
    }

    public String toHex() {
        return String.format("#%02X%02X%02X", r, g, b);
    }

    private static String expandShorthand(String value) {
        StringBuilder sb = new StringBuilder();
        for (char c : value.toCharArray()) {
            sb.append(c).append(c);
        }
        return sb.toString();
    }

    private static void requireChannel(int channel) {
        if (channel < 0 || channel > 255) {
            throw new IllegalArgumentException("Farbkanal außerhalb 0..255: " + channel);
        }
    }
}
