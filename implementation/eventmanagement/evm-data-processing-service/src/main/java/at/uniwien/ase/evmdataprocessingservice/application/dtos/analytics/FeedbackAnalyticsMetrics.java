package at.uniwien.ase.evmdataprocessingservice.application.dtos.analytics;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Getter
@RequiredArgsConstructor
public class FeedbackAnalyticsMetrics {
    private final int feedbackCount;
    private final Map<String, Double> averageRatingGiven;
    private final Map<String, Map<String, Integer>> ratingsDistribution;
}
