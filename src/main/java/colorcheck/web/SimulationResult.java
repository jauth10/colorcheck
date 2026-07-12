package colorcheck.web;

import java.util.List;

public record SimulationResult(String originalDataUri, List<SimulatedImage> simulations) {
}
