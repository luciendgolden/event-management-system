package at.uniwien.ase.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping
public class TagController {
	@PostMapping("/tag")
	@ResponseStatus(HttpStatus.CREATED)
	public String createBookmark() {
		return "Tag created";
	}

	@GetMapping("/getTagUser")
	public String getBookmarkUser() {
		return "{\n" +
				"  \"userId\": \"123\",\n" +
				"  \"tags\": [\n" +
				"    {\n" +
				"      \"tagId\": \"456\",\n" +
				"      \"tag\": \"Sport\",\n" +
				"      \"eventId\": \"789\",\n" +
				"      \"eventName\": \"MockEvent\",\n" +
				"      \"eventDate\": \"2023-04-22\",\n" +
				"      \"eventLocation\": \"Vienna\"\n" +
				"    }\n" +
				"  ]\n" +
				"}";
	}

	@DeleteMapping("/deleteTag")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void tagDeleted() {
		// Perform bookmark deletion logic here
	}

}

