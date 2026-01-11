package at.uniwien.ase.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping
public class EventController {
	@PostMapping("/createEvent")
	@ResponseStatus(HttpStatus.CREATED)
	public String createEvent() {
		return "Event created";
	}

	@PostMapping("/updateEvent")
	@ResponseStatus(HttpStatus.ACCEPTED)
	public String updateEvent() {
		return "Event updated";
	}

	@DeleteMapping("/deleteEvent")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteEvent() {
		// Perform bookmark deletion logic here
	}
}

