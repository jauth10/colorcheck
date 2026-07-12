package colorcheck.config;

import colorcheck.contrast.ContrastService;
import colorcheck.vision.ColorBlindnessSimulator;
import colorcheck.vision.ImageSimulationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ContrastService contrastService() {
        return new ContrastService();
    }

    @Bean
    public ColorBlindnessSimulator colorBlindnessSimulator() {
        return new ColorBlindnessSimulator();
    }

    @Bean
    public ImageSimulationService imageSimulationService(ColorBlindnessSimulator simulator) {
        return new ImageSimulationService(simulator);
    }
}
