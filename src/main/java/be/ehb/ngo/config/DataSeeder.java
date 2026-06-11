package be.ehb.ngo.config;

import be.ehb.ngo.model.Event;
import be.ehb.ngo.model.Location;
import be.ehb.ngo.repository.EventRepository;
import be.ehb.ngo.repository.LocationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final LocationRepository locationRepository;
    private final EventRepository eventRepository;

    public DataSeeder(LocationRepository locationRepository, EventRepository eventRepository) {
        this.locationRepository = locationRepository;
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(String... args) {
        if (locationRepository.count() > 0) {
            return;
        }

        Location campusKaai = locationRepository.save(
                new Location("Campus Kaai", "Nijverheidskaai 170, 1070 Anderlecht", 120));
        Location gemeenschapshuis = locationRepository.save(
                new Location("Gemeenschapshuis Cureghem", "Rue de la Procession 40, 1070 Anderlecht", 80));
        Location buurtcentrum = locationRepository.save(
                new Location("Buurtcentrum Moortebeek", "Square Moortebeek 1, 1070 Anderlecht", 50));

        seedEvent("Voedselbank distributie", "Maandelijkse uitdeling van voedselpakketten aan gezinnen in nood.",
                "Solidariteit Anderlecht", "contact@solidariteit-anderlecht.be",
                LocalDateTime.now().plusDays(3).withHour(10).withMinute(0), campusKaai);
        seedEvent("Digitale inclusie workshop", "Gratis cursus basiskennis computer en internet voor senioren.",
                "Partner Digitaal Samen", "info@digitaalsamen.be",
                LocalDateTime.now().plusDays(7).withHour(14).withMinute(30), gemeenschapshuis);
        seedEvent("Buurtkruidenier initiatief", "Opstart van een collectieve tuin voor de wijk.",
                "Solidariteit Anderlecht", "contact@solidariteit-anderlecht.be",
                LocalDateTime.now().plusDays(10).withHour(9).withMinute(0), buurtcentrum);
        seedEvent("Juridische adviesspreekuur", "Gratis juridisch advies voor huurders en werkzoekenden.",
                "Partner Recht voor Allen", "advies@rechtvoorallen.be",
                LocalDateTime.now().plusDays(14).withHour(18).withMinute(0), campusKaai);
        seedEvent("Kledingruilbeurs", "Breng kleding die je niet meer draagt en neem iets mee dat je nodig hebt.",
                "Solidariteit Anderlecht", "contact@solidariteit-anderlecht.be",
                LocalDateTime.now().plusDays(21).withHour(11).withMinute(0), gemeenschapshuis);
        seedEvent("Gezinsuitstap naar het park", "Gratis uitstap voor gezinnen met beperkte middelen.",
                "Partner Plein Public", "uitstap@pleinpublic.be",
                LocalDateTime.now().plusDays(28).withHour(13).withMinute(0), buurtcentrum);
        seedEvent("Taalcafé Nederlands", "Informele ontmoetingsplaats om Nederlands te oefenen.",
                "Solidariteit Anderlecht", "contact@solidariteit-anderlecht.be",
                LocalDateTime.now().plusDays(35).withHour(19).withMinute(0), campusKaai);
        seedEvent("Jobcoach sessie", "Individuele begeleiding bij sollicitaties en CV-opmaak.",
                "Partner Werk & Welzijn", "coach@werkwelzijn.be",
                LocalDateTime.now().plusDays(42).withHour(10).withMinute(30), gemeenschapshuis);
        seedEvent("Kinderatelier creatief", "Creatieve middag voor kinderen van 6 tot 12 jaar.",
                "Solidariteit Anderlecht", "contact@solidariteit-anderlecht.be",
                LocalDateTime.now().plusDays(49).withHour(15).withMinute(0), buurtcentrum);
        seedEvent("Buurtvergadering", "Open vergadering over toekomstplannen in de wijk.",
                "Solidariteit Anderlecht", "contact@solidariteit-anderlecht.be",
                LocalDateTime.now().plusDays(56).withHour(20).withMinute(0), campusKaai);
        seedEvent("Gezondheidskraam", "Gratis bloeddrukmeting en gezondheidsadvies.",
                "Partner Zorg voor Allen", "zorg@zorgvoorallen.be",
                LocalDateTime.now().plusDays(63).withHour(9).withMinute(30), gemeenschapshuis);
    }

    private void seedEvent(String title, String description, String organization,
                           String contactEmail, LocalDateTime timestamp, Location location) {
        Event event = new Event();
        event.setTitle(title);
        event.setDescription(description);
        event.setOrganization(organization);
        event.setContactEmail(contactEmail);
        event.setTimestamp(timestamp);
        event.setLocation(location);
        eventRepository.save(event);
    }
}
