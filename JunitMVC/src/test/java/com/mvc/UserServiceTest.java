package com.mvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.mvc.entity.User;
import com.mvc.repository.UserRepository;
import com.mvc.service.UserService;

@ExtendWith(MockitoExtension.class) // Enables Mockito in JUnit 5
public class UserServiceTest {
    
	@Mock
	private UserRepository userRepository;  // Mock dependency

	@InjectMocks
	private UserService userService;  // The class we're testing
	
	//=================================================================
	@Test
	public void testGetUserName_Found() {
		when(userRepository.findById(1)).thenReturn(Optional.of(new User(1,"Samad")));
		
		String name = userService.getUserName(1);
		
		assertEquals("Samad", name);
		verify(userRepository,times(1)).findById(1);
	}
	
	//=================================================================
	
	@Test
    void testGetUserName_NotFound() {
		when(userRepository.findById(2)).thenReturn(Optional.empty());
		
		String name = userService.getUserName(2);
		
		assertEquals("Unknown User", name);
		verify(userRepository,times(1)).findById(2);
	}

}
