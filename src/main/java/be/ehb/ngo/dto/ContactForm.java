package be.ehb.ngo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ContactForm {

    @NotBlank(message = "Naam is verplicht.")
    @Size(max = 100, message = "Naam mag maximaal 100 tekens bevatten.")
    private String name;

    @NotBlank(message = "E-mailadres is verplicht.")
    @Email(message = "Geef een geldig e-mailadres in.")
    private String email;

    @NotBlank(message = "Onderwerp is verplicht.")
    @Size(max = 150, message = "Onderwerp mag maximaal 150 tekens bevatten.")
    private String subject;

    @NotBlank(message = "Bericht is verplicht.")
    @Size(max = 3000, message = "Bericht mag maximaal 3000 tekens bevatten.")
    private String message;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
