package at.uniwien.ase.evmdataprocessingservice.application.dtos.search;

import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class SearchCriteriaRequest {
    private final @NonNull LocalDate from;
    private final String location;
    private final Integer minCapacity;
    private final List<String> keywords;
}
