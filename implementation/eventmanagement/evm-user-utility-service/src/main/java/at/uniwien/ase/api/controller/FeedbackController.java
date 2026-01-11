package at.uniwien.ase.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping
public class FeedbackController {
	@PostMapping("/feedback")
	@ResponseStatus(HttpStatus.CREATED)
	public String createBookmark() {
		return "Feedback created";
	}

	@GetMapping("/getOpenFeedbackUser")
	public String getBookmarkUser() {
		return "{\n" +
				"  \"userId\": \"123\",\n" +
				"  \"events\": [\n" +
				"    {\n" +
				"      \"eventId\": \"789\",\n" +
				"      \"eventName\": \"MockEvent\",\n" +
				"      \"eventDate\": \"2023-04-22\",\n" +
				"      \"eventLocation\": \"Vienna\"\n" +
				"    }\n" +
				"  ]\n" +
				"}";
	}

}

