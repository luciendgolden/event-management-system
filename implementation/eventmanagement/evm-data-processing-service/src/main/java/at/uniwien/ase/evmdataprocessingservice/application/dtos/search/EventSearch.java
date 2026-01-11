package at.uniwien.ase.evmdataprocessingservice.application.dtos.search;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Getter
@RequiredArgsConstructor
public class EventSearch {
    private final SearchCriteriaRequest searchCriteriaRequest;
    private final List<EventDTO> searchResults;
}
