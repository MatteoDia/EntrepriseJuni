package be.ehb.ngo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public class EventForm {

    @NotNull(message = "Kies een datum en tijdstip.")
    @FutureOrPresent(message = "Het tijdstip mag niet in het verleden liggen.")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime timestamp;

    @NotBlank(message = "Titel is verplicht.")
    @Size(max = 150, message = "Titel mag maximaal 150 tekens bevatten.")
    private String title;

    @NotBlank(message = "Omschrijving is verplicht.")
    @Size(max = 2000, message = "Omschrijving mag maximaal 2000 tekens bevatten.")
    private String description;

    @NotBlank(message = "Organisatie is verplicht.")
    @Size(max = 120, message = "Organisatie mag maximaal 120 tekens bevatten.")
    private String organization;

    @NotBlank(message = "E-mailadres is verplicht.")
    @Email(message = "Geef een geldig e-mailadres in.")
    private String contactEmail;

    @NotNull(message = "Kies een locatie.")
    private Long locationId;

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }
}
