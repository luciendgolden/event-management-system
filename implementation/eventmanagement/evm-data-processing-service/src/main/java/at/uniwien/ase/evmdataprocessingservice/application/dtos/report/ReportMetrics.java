package at.uniwien.ase.evmdataprocessingservice.application.dtos.report;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Getter
@RequiredArgsConstructor
public class ReportMetrics {
    private final int attendeeCount;
    private final int bookmarkedCount;
    private final double averageRating;
    private final int feedbackCount;
}
