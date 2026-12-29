package de.likeherotozero.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import de.likeherotozero.model.Emission;
import de.likeherotozero.model.Emission2;
import de.likeherotozero.repository.EmissionRepository;
import jakarta.validation.Valid;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final EmissionRepository repository;

    public AdminController(
            EmissionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String verwaltung(Model model) {

        model.addAttribute(
            "emissionen",
            repository.findAll()
        );

        model.addAttribute(
            "form",
            new Emission2()
        );

        return "admin";
    }

    @GetMapping("/edit/{id}")
    public String bearbeiten(
            @PathVariable Long id,
            Model model) {

        Emission emission = repository.findById(id)
            .orElseThrow(() ->
                new org.springframework.web.server
                    .ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND
                    )
            );

        Emission2 form = new Emission2();

        form.setId(emission.getId());
        form.setLand(emission.getLand());
        form.setJahr(emission.getJahr());
        form.setCo2Kt(emission.getCo2Kt());

        model.addAttribute(
            "emissionen",
            repository.findAll()
        );

        model.addAttribute("form", form);

        return "admin";
    }

    @PostMapping("/save")
    public String speichern(
            @Valid @ModelAttribute("form")
            Emission2 form,
            BindingResult result,
            Model model) {

        if (form.getLand() != null) {
            form.setLand(form.getLand().trim());
        }

        if (!result.hasErrors()) {

            var vorhanden = repository.findByLandAndJahr(
                form.getLand(),
                form.getJahr()
            );

            if (vorhanden.isPresent()
                    && !vorhanden.get().getId()
                        .equals(form.getId())) {

                result.rejectValue(
                    "jahr",
                    "duplicate",
                    "Für dieses Land und Jahr existiert bereits ein Datensatz."
                );
            }
        }

        if (result.hasErrors()) {

            model.addAttribute(
                "emissionen",
                repository.findAll()
            );

            return "admin";
        }

        Emission emission;

        if (form.getId() == null) {

            emission = new Emission();

        } else {

            emission = repository
                .findById(form.getId())
                .orElseThrow(() ->
                    new org.springframework.web.server
                        .ResponseStatusException(
                            org.springframework.http.HttpStatus.NOT_FOUND
                        )
                );
        }

        emission.setLand(form.getLand());
        emission.setJahr(form.getJahr());
        emission.setCo2Kt(form.getCo2Kt());

        repository.save(emission);

        return "redirect:/admin?success";
    }
}