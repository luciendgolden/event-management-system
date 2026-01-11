package at.uniwien.ase.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping
public class BookmarkController {
	@PostMapping("/bookmark")
	@ResponseStatus(HttpStatus.CREATED)
	public String createBookmark() {
		return "Bookmark created";
	}

	@GetMapping("/getBookmarkUser")
	public String getBookmarkUser() {
		return "{\n" +
				"  \"userId\": \"123\",\n" +
				"  \"bookmarks\": [\n" +
				"    {\n" +
				"      \"bookmarkId\": \"456\",\n" +
				"      \"eventId\": \"789\",\n" +
				"      \"eventName\": \"MockEvent\",\n" +
				"      \"eventDate\": \"2023-04-22\",\n" +
				"      \"eventLocation\": \"Vienna\"\n" +
				"    }\n" +
				"  ]\n" +
				"}";
	}

	@DeleteMapping("/deleteBookmark")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void bookmarkDeleted() {
		// Perform bookmark deletion logic here
	}

}

