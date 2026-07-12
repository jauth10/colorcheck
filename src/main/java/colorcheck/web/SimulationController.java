package colorcheck.web;

import colorcheck.vision.ColorVisionDeficiency;
import colorcheck.vision.ImageSimulationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class SimulationController {

    private final ImageSimulationService simulationService;

    public SimulationController(ImageSimulationService simulationService) {
        this.simulationService = simulationService;
    }

    @GetMapping("/simulation")
    public String form() {
        return "simulation";
    }

    @PostMapping("/simulation")
    public String simulate(@RequestParam(value = "image", required = false) MultipartFile image, Model model) {
        if (image == null || image.isEmpty()) {
            model.addAttribute("error", "Bitte eine Bilddatei auswählen.");
            return "simulation";
        }
        try {
            BufferedImage source = ImageIO.read(image.getInputStream());
            if (source == null) {
                model.addAttribute("error", "Die Datei konnte nicht als Bild gelesen werden.");
                return "simulation";
            }
            List<SimulatedImage> simulations = new ArrayList<>();
            for (ColorVisionDeficiency type : ColorVisionDeficiency.values()) {
                BufferedImage simulated = simulationService.simulate(source, type);
                simulations.add(new SimulatedImage(type.label(), Images.toPngDataUri(simulated)));
            }
            model.addAttribute("result", new SimulationResult(Images.toPngDataUri(source), simulations));
        } catch (IOException ex) {
            model.addAttribute("error", "Das Bild konnte nicht verarbeitet werden.");
        }
        return "simulation";
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String onTooLarge(Model model) {
        model.addAttribute("error", "Die Datei ist zu groß (max. 5 MB).");
        return "simulation";
    }
}
