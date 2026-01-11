package at.uniwien.ase.evmdataprocessingservice.application.dtos.analytics;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Date;

@Getter
@RequiredArgsConstructor
public class FeedbackAnalytics {
    private final String eventID;
    private final String attendeeID;
    private final Date generatedAt;
    private final FeedbackAnalyticsMetrics feedbackAnalyticsMetrics;
}
