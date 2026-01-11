package at.uniwien.ase.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping
public class AttendanceController {
	@GetMapping("/registerUser")
	public String registerUser() {
		return "{\n" +
				"  \"eventId\": \"event-123\",\n"+
				"  \"userId\": \"user-123\",\n"+
				"}";
	}



}

