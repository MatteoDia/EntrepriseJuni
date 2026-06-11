package be.ehb.ngo.repository;

import be.ehb.ngo.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findTop10ByOrderByTimestampDesc();
}
