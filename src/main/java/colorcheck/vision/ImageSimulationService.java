package colorcheck.vision;

import colorcheck.color.RgbColor;

import java.awt.image.BufferedImage;

public class ImageSimulationService {

    private final ColorBlindnessSimulator simulator;

    public ImageSimulationService(ColorBlindnessSimulator simulator) {
        this.simulator = simulator;
    }

    public BufferedImage simulate(BufferedImage source, ColorVisionDeficiency type) {
        int width = source.getWidth();
        int height = source.getHeight();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = source.getRGB(x, y);
                RgbColor original = new RgbColor((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF);
                RgbColor simulated = simulator.simulate(original, type);
                result.setRGB(x, y, (simulated.r() << 16) | (simulated.g() << 8) | simulated.b());
            }
        }
        return result;
    }
}
