package Services;

import java.util.Optional;

import DTO.UserDTO;
import Model.User;
import Repository.UserRepository;

public class UserServices {
	
	UserRepository repo;
	
	public UserServices(UserRepository  repo) {
		this.repo=repo;
	}
	
	public UserDTO createUser(User user) {
		
		try {
			
			Optional<User> currentuser  = Optional.ofNullable(repo.findByEmail(user.email));
			if(!currentuser.isPresent()) {
				repo.save(user);
				UserDTO newUser = new UserDTO();
				newUser.setId(user.getId());
				newUser.setFullName(user.getFullName());
				newUser.setEmail(user.getEmail());
				newUser.setActive(true);
				newUser.setPhone(user.getPhone());
				newUser.setCity(user.getCity());
				newUser.setRole(user.getRole());
				return newUser;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		return null;
	}

}
