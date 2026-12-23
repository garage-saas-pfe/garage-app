package dz.garage.shared.web;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccueilController {

    @GetMapping("/")
    public String accueil() {
        return "accueil";
    }

    @GetMapping("/accueil/heure")
    public String heure(Model model) {
        model.addAttribute("heure", LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        return "fragments/heure :: heure";
    }
}
