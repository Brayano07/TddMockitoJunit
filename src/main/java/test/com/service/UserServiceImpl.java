package test.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import test.com.exception.CustomException;
import test.com.model.User;
import test.com.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	
		@Autowired
		private UserRepository userRepository;
		
        @Override
	    public User createUser(String firstName,
	                           String lastName,
	                           String email,
	                           String password,
	                           String repeatPassword) {

        	User user = new User(firstName, lastName, email);
	        
	        
   	     
	        boolean result = userRepository.save(user);
	        
	        if(!result ) throw new CustomException("Error al crear usuario");

	        return user;

	    }
	

}
