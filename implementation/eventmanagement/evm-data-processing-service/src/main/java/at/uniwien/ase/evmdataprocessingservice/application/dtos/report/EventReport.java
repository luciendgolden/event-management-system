package at.uniwien.ase.evmdataprocessingservice.application.dtos.report;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Getter
@RequiredArgsConstructor
public class EventReport {
    private final String eventID;
    private final String organizerID;
    private final Date generatedAt;
    private final ReportMetrics metrics;
}
