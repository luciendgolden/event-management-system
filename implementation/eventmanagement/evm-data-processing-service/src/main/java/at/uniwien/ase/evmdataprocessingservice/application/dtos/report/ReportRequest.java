package at.uniwien.ase.evmdataprocessingservice.application.dtos.report;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ReportRequest {
    private final String organizerID;
    private final String eventID;
}
