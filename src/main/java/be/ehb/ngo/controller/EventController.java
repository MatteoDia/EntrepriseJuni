package be.ehb.ngo.controller;

import be.ehb.ngo.dto.EventForm;
import be.ehb.ngo.service.EventService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/new")
    public String showNewForm(Model model) {
        if (!model.containsAttribute("eventForm")) {
            model.addAttribute("eventForm", new EventForm());
        }
        model.addAttribute("locations", eventService.findAllLocations());
        return "new";
    }

    @PostMapping("/new")
    public String createEvent(@Valid @ModelAttribute("eventForm") EventForm eventForm,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("locations", eventService.findAllLocations());
            return "new";
        }

        eventService.createEvent(eventForm);
        redirectAttributes.addFlashAttribute("successMessage", "Evenement succesvol toegevoegd.");
        return "redirect:/";
    }

    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        return eventService.findById(id)
                .map(event -> {
                    model.addAttribute("event", event);
                    return "details";
                })
                .orElse("redirect:/");
    }
}
