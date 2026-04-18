package com.mvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.mvc.controller.UserController;
import com.mvc.service.UserService;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {
	@Mock
	private UserService mockService;
	
	@InjectMocks
	private UserController controller;
	
//==============================================================	
	@Test
	 void testGetUserName_Found() {
		 // Mock the service
		when(mockService.getUserName(1)).thenReturn("sam");
		 
		// Inject into controller
		UserController uc = new UserController(mockService);
		
		//call method and Assert 
		assertEquals("sam", uc.getUserName(1));
		
		//Verify interraction
		verify(mockService, times(1)).getUserName(1);
	 
	 }
//==============================================================
	@Test
	void testGetUserName_NotFound() {
		UserService mockService = mock(UserService.class);
		when(mockService.getUserName(2)).thenReturn("Unknown User");
		
		UserController controller = new  UserController(mockService);
		
		assertEquals("Unknown User", controller.getUserName(2));
		
		verify(mockService,times(1)).getUserName(2);
	}
}













