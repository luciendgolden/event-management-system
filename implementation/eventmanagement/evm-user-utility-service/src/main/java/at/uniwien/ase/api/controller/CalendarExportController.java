package at.uniwien.ase.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calendarexport")
public class CalendarExportController {

    @PostMapping
    public ResponseEntity<String> exportCalendarData(@RequestBody ExportRequest request) {
        String eventId = request.getEventId();
        String exportFormat = request.getExportFormat();
        String exportedData = "";

        if ("ICS".equalsIgnoreCase(exportFormat)) {
            exportedData = "BEGIN:VCALENDAR\n" +
                    "VERSION:2.0\n" +
                    "PRODID:-//EventService//Calendar Export//EN\n" +
                    "BEGIN:VEVENT\n" +
                    "UID:" + eventId + "@event.com\n" +
                    "SUMMARY:Mock Event\n" +
                    "DTSTART:20230425T090000Z\n" +
                    "DTEND:20230425T100000Z\n" +
                    "END:VEVENT\n" +
                    "END:VCALENDAR";
        } else if ("XML".equalsIgnoreCase(exportFormat)) {
            exportedData = "<event>\n" +
                    "  <id>" + eventId + "</id>\n" +
                    "  <summary>Mock Event</summary>\n" +
                    "  <dtstart>2023-04-25T09:00:00Z</dtstart>\n" +
                    "  <dtend>2023-04-25T10:00:00Z</dtend>\n" +
                    "</event>";
        } else if ("JSON".equalsIgnoreCase(exportFormat)) {
            exportedData = "{\n" +
                    "  \"id\": \"" + eventId + "\",\n" +
                    "  \"summary\": \"Mock Event\",\n" +
                    "  \"dtstart\": \"2023-04-25T09:00:00Z\",\n" +
                    "  \"dtend\": \"2023-04-25T10:00:00Z\"\n" +
                    "}";
        }

        return ResponseEntity.ok().body("{\"exportedData\": \"" + exportedData + "\"}");
    }
    public static class ExportRequest {
        private String eventId;
        private String exportFormat;

        public String getEventId() {
            return eventId;
        }

        public void setEventId(String eventId) {
            this.eventId = eventId;
        }

        public String getExportFormat() {
            return exportFormat;
        }

        public void setExportFormat(String exportFormat) {
            this.exportFormat = exportFormat;
        }
    }
}
