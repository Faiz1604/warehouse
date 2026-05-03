package Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import Model.User;

public interface UserRepository extends JpaRepository<User, UUID>{

	User findByEmail(String email);
	
	

}
