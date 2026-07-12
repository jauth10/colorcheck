package colorcheck.web;

import colorcheck.color.ColorParseException;
import colorcheck.color.RgbColor;
import colorcheck.contrast.ContrastService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContrastController {

    private final ContrastService contrastService;

    public ContrastController(ContrastService contrastService) {
        this.contrastService = contrastService;
    }

    @GetMapping({"/", "/contrast"})
    public String form(Model model) {
        model.addAttribute("form", new ContrastForm());
        return "contrast";
    }

    @PostMapping("/contrast")
    public String check(@ModelAttribute("form") ContrastForm form, Model model) {
        try {
            RgbColor foreground = RgbColor.fromHex(form.getForeground());
            RgbColor background = RgbColor.fromHex(form.getBackground());
            model.addAttribute("result", contrastService.evaluate(foreground, background));
        } catch (ColorParseException ex) {
            model.addAttribute("error", ex.getMessage());
        }
        return "contrast";
    }
}
