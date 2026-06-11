package be.ehb.ngo.controller;

import be.ehb.ngo.dto.ContactForm;
import be.ehb.ngo.service.MailService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactController {

    private final MailService mailService;

    public ContactController(MailService mailService) {
        this.mailService = mailService;
    }

    @GetMapping("/contact")
    public String showContactForm(Model model) {
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "contact";
    }

    @PostMapping("/contact")
    public String sendContactMessage(@Valid @ModelAttribute("contactForm") ContactForm contactForm,
                                     BindingResult bindingResult,
                                     RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "contact";
        }

        try {
            mailService.sendContactMessage(contactForm);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Bedankt! Je bericht is verzonden naar onze administrators.");
            return "redirect:/contact";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Het bericht kon niet worden verzonden. Controleer je Mailtrap-configuratie.");
            redirectAttributes.addFlashAttribute("contactForm", contactForm);
            return "redirect:/contact";
        }
    }
}
