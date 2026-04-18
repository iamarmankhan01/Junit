package com.app;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.app.model.Student;

@SpringBootTest
class UnitDemoApplicationTests {

	@Test
	void contextLoads() {
	}
	@Test
	public void StudentName() {
		Student s = new Student();
		String realname = s.name("Arman");
		String verifyname = "Arman";
		
		Assertions.assertEquals(realname, verifyname);
		
	}
	
	@Test
	public void StudentAge() {
		Student student= new Student();
		int actualAge = student.age(24);
		int verifyAge = 24;
		
		Assertions.assertEquals(actualAge, verifyAge);
	}
	
	@Test
	public void SelectedCourse() {
		Student student= new Student();
		String givencourse = student.SelectedCourse("Full Stack");
		String verifycourse = "Full Stack";
		Assertions.assertEquals(givencourse, verifycourse);
	}
	
	 @Test
	    public void CoursePrice() {
	        Student student = new Student();

	        double actualPrice = student.CoursePrice(25000);
	        float expectedPrice = 25000f;

	        Assertions.assertEquals(expectedPrice, actualPrice, 0.001f);
	    }

}
