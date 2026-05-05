package examples;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class CalculatorTest {
	Calculator calc;
	@BeforeEach
	public void setup() {
		calc = new Calculator();
		
	}
	@Test
	public void addTest() {
	
		int result = calc.add(10, 20);
		
		Assertions.assertEquals(30, result,"test is Failed ");
	}
	@Test
	public void multest(){
		
		int result_mul = calc.multiply(10,20);
		
		Assertions.assertEquals(200, result_mul);
		
	}
}