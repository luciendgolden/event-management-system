package at.uniwien.ase.evmauthservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/mock")
public class TestController {
	@GetMapping("/")
	public String index() {
		return "Greetings from Spring Boot!";
	}
	
	@PostMapping("/login")
    public String login(@RequestParam("userName") String userName, @RequestParam("password") String password) {
        String token = "tokentoken";         
        return token;
    }

	@PostMapping("/authenticateToken")
    public String authenticateToken(@RequestParam("token") String token) {
        String validate = "{\"token\":\""+token+"\",\"userid\":\"123\", \"username\":\"abc\",\"role\":\"attendee\"}";         
        return validate;
    }

	@GetMapping("/getUserEmail")
	public String getUserEmail(@RequestParam("userName") String userName) {
		return userName+"@gmail.com";
	}

	@PostMapping("/logout")
    public String logout(@RequestParam("userName") String userName) {
        return "bye";
    }
}
