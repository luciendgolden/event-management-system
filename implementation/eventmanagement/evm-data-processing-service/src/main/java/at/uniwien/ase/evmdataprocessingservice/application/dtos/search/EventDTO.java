package at.uniwien.ase.evmdataprocessingservice.application.dtos.search;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class EventDTO {
    private final String eventId;
    private final String eventName;
    private final LocalDate eventDate;
    private final String eventLocation;
    private final Integer eventCapacity;
    private final List<String> eventKeywords;
}
