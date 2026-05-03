package Controllers;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import DTO.UserDTO;
import Model.User;
import Services.UserServices;

@RestController
@RequestMapping("/user")
public class Controller {
	UserServices userService;
	public Controller(UserServices userService) {
		userService = this.userService;
	}
	
	@PostMapping("/register")
	public UserDTO createUser(@RequestBody User user) {
		return userService.createUser(user);
		
		
	}

}
