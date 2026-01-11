package at.uniwien.ase.evmdataprocessingservice.application.dtos.analytics;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class AnalyticsRequest {
    private final String attendeeID;
    private final String eventID;
}
