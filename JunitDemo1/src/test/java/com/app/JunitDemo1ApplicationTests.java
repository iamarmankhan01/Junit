package com.app;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.app.model.Calculator;

@SpringBootTest
class JunitDemo1ApplicationTests {

	
	@Test
	public void testAdd() {
		Calculator cal = new Calculator();
		int actualValue = cal.add(10, 20);
		int expectedValue = 30;
		
		Assertions.assertEquals(expectedValue, actualValue);
	}

    @Test
	public void testMul() {
		Calculator cal = new Calculator();
		int acutalValue = cal.mul(10, 10);
		int expetedValue = 100;
		
		Assertions.assertEquals(expetedValue,acutalValue);
	}
}
