package test.com;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import test.com.model.User;
import test.com.repository.UserRepository;
import test.com.service.UserService;
import test.com.service.UserServiceImpl;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
	
	@InjectMocks
	UserServiceImpl userService;
	
	@Mock
	UserRepository userRepository;

	@DisplayName("create user object")
	@Test
	void testCreateUser_whenUserDetailProvided_returnsUserObject()
	{
		 //UserService userService = new UserServiceImpl();
	        String firstName = "Sergey";
	        String lastName  = "Kargopolov";
	        String email = "test@test.com";
	        String password = "12345678";
	        String repeatPassword = "12345678";
	        
	        Mockito.when(userRepository.save(Mockito.any(User.class))).thenReturn(true);

	        // Act
	        User user = userService.createUser(firstName, lastName, email, password, repeatPassword);

	        // Assert
	        assertNotNull(user, "The createUser() should not have returned null");
	        assertEquals(firstName, user.getFirstName(), "User's first name is incorrect.");
	        assertEquals(lastName, user.getLastName(), "User's last name is incorrect");
	        assertEquals(email, user.getEmail(), "User's email is incorrect");
	
	       Mockito.verify(userRepository, Mockito.times(1) ).save(Mockito.any(User.class));
	}
}
