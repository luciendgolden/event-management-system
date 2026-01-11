package at.uniwien.ase.evmdataprocessingservice.presentation.controllers.mock;

import at.uniwien.ase.evmdataprocessingservice.application.dtos.analytics.AnalyticsRequest;
import at.uniwien.ase.evmdataprocessingservice.application.dtos.analytics.FeedbackAnalytics;
import at.uniwien.ase.evmdataprocessingservice.application.dtos.analytics.FeedbackAnalyticsMetrics;
import at.uniwien.ase.evmdataprocessingservice.application.dtos.report.EventReport;
import at.uniwien.ase.evmdataprocessingservice.application.dtos.report.ReportMetrics;
import at.uniwien.ase.evmdataprocessingservice.application.dtos.report.ReportRequest;
import at.uniwien.ase.evmdataprocessingservice.application.dtos.search.EventSearch;
import at.uniwien.ase.evmdataprocessingservice.application.dtos.search.SearchCriteriaRequest;
import at.uniwien.ase.evmdataprocessingservice.application.dtos.search.EventDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/data-processing/mock")
public class MockApiController {

    @GetMapping("/events/search")
    public ResponseEntity<EventSearch> searchEvents(@RequestParam(value = "date") LocalDate from,
                                                    @RequestParam(value = "location", required = false) String location,
                                                    @RequestParam(value = "capacity", required = false) Integer minCapacity,
                                                    @RequestParam(value = "keywords", required = false) List<String> keywords) {
        SearchCriteriaRequest searchCriteriaRequest = new SearchCriteriaRequest(from, location, minCapacity, keywords);

        ArrayList eventKeywords = new ArrayList<>();
        eventKeywords.add("jazz");
        eventKeywords.add("music");
        eventKeywords.add("night");

        EventDTO event = new EventDTO("event-1234", "Jazz Night", LocalDate.now(), "New York City", 150, eventKeywords);

        ArrayList<EventDTO> eventList = new ArrayList<>();
        eventList.add(event);

        EventSearch eventSearch = new EventSearch(searchCriteriaRequest, eventList);

        //TODO - call service classes here

        return ResponseEntity.ok(eventSearch);
    }

    @PostMapping("/getReport")
    public ResponseEntity<EventReport> getReport(@RequestBody ReportRequest reportRequest) {
        String organizerID = reportRequest.getOrganizerID();
        String eventID = reportRequest.getEventID();

        // Create attendanceStatus map
        Map<String, Integer> attendanceStatus = new HashMap<>();
        attendanceStatus.put("Confirmed", 100);

        // Create ReportMetrics instance
        ReportMetrics metrics = new ReportMetrics(120, 80, 4.2, 75);

        // Create EventReport instance
        EventReport eventReport = new EventReport(eventID, organizerID, new Date(), metrics);

        //TODO - call service classes here

        return ResponseEntity.ok(eventReport);
    }

    @PostMapping("/getFeedbackAnalytics")
    public ResponseEntity<FeedbackAnalytics> getFeedbackAnalytics(@RequestBody AnalyticsRequest analyticsRequest) {
        String attendeeID = analyticsRequest.getAttendeeID();
        String eventID = analyticsRequest.getEventID();

        // Create averageRatingGiven map
        Map<String, Double> averageRatingGiven = new HashMap<>();
        averageRatingGiven.put("SuitableLocation", 3.8);
        averageRatingGiven.put("AccuracyOfDescription", 3.9);

        // Create ratingsDistribution map for SuitableLocation
        Map<String, Integer> suitableLocationRatings = new HashMap<>();
        suitableLocationRatings.put("1", 2);
        suitableLocationRatings.put("2", 3);
        suitableLocationRatings.put("3", 5);
        suitableLocationRatings.put("4", 7);
        suitableLocationRatings.put("5", 3);

        // Create ratingsDistribution map for AccuracyOfDescription
        Map<String, Integer> accuracyOfDescriptionRatings = new HashMap<>();
        accuracyOfDescriptionRatings.put("1", 1);
        accuracyOfDescriptionRatings.put("2", 4);
        accuracyOfDescriptionRatings.put("3", 6);
        accuracyOfDescriptionRatings.put("4", 7);
        accuracyOfDescriptionRatings.put("5", 2);

        // Create ratingsDistribution map
        Map<String, Map<String, Integer>> ratingsDistribution = new HashMap<>();
        ratingsDistribution.put("SuitableLocation", suitableLocationRatings);
        ratingsDistribution.put("AccuracyOfDescription", accuracyOfDescriptionRatings);

        // Create Metrics instance
        FeedbackAnalyticsMetrics feedbackAnalyticsMetrics = new FeedbackAnalyticsMetrics(20, averageRatingGiven, ratingsDistribution);

        // Create FeedbackAnalytics instance
        FeedbackAnalytics feedbackAnalytics = new FeedbackAnalytics(eventID, attendeeID, new Date(), feedbackAnalyticsMetrics);

        return ResponseEntity.ok(feedbackAnalytics);
    }

}
