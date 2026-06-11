package be.ehb.ngo.service;

import be.ehb.ngo.dto.EventForm;
import be.ehb.ngo.model.Event;
import be.ehb.ngo.model.Location;
import be.ehb.ngo.repository.EventRepository;
import be.ehb.ngo.repository.LocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final LocationRepository locationRepository;

    public EventService(EventRepository eventRepository, LocationRepository locationRepository) {
        this.eventRepository = eventRepository;
        this.locationRepository = locationRepository;
    }

    public List<Event> findLatestTen() {
        return eventRepository.findTop10ByOrderByTimestampDesc();
    }

    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }

    public List<Location> findAllLocations() {
        return locationRepository.findAll();
    }

    @Transactional
    public Event createEvent(EventForm form) {
        Location location = locationRepository.findById(form.getLocationId())
                .orElseThrow(() -> new IllegalArgumentException("Onbekende locatie."));

        Event event = new Event();
        event.setTimestamp(form.getTimestamp());
        event.setTitle(form.getTitle());
        event.setDescription(form.getDescription());
        event.setOrganization(form.getOrganization());
        event.setContactEmail(form.getContactEmail());
        event.setLocation(location);

        return eventRepository.save(event);
    }
}
