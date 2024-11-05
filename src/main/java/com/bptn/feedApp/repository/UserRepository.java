package com.bptn.feedApp.repository;

import com.bptn.feedApp.jpa.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

	// SELECT * FROM WHERE username ?
    Optional<User> findByUsername(String username);
    // SELECT * FROM WHERE emailId ?
    Optional<User> findByEmailId(String email);	
	
	
}
