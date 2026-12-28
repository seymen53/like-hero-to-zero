package de.likeherotozero.controller;

import de.likeherotozero.repository.EmissionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final EmissionRepository repository;

    public HomeController(EmissionRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String startseite(
            @RequestParam(required = false)
            String land,
            Model model) {

        model.addAttribute("projektname", "Like Hero To Zero");
        model.addAttribute("laender", repository.findAllLaender());
        model.addAttribute("auswahl", land);

        if (land != null && !land.isBlank()) {

            repository.findFirstByLandOrderByJahrDesc(land)
                .ifPresentOrElse(
                    emission -> model.addAttribute("emission", emission),
                    () -> model.addAttribute("fehlermeldung",
                            "Keine Emissionsdaten gefunden.")
                );
        }

        return "index";
    }
}