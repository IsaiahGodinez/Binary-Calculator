package com.ontariotechu.sofe3980U;

/**
 * Binary Calculator Application
 *
 */
public class App
{
	public static void main(String[] args)
	{
		// Create two binary numbers for testing
		Binary num1 = new Binary("10001000");
		Binary num2 = new Binary("111000");

		System.out.println("First binary number is " + num1.getValue());
		System.out.println("Second binary number is " + num2.getValue());

		// Test Addition
		Binary sum = Binary.add(num1, num2);
		System.out.println("Their summation is " + sum.getValue());

		// Test OR operation
		Binary orResult = Binary.or(num1, num2);
		System.out.println("Their OR result is " + orResult.getValue());

		// Test AND operation
		Binary andResult = Binary.and(num1, num2);
		System.out.println("Their AND result is " + andResult.getValue());

		// Test Multiply operation
		Binary multiplyResult = Binary.multiply(num1, num2);
		System.out.println("Their multiplication is " + multiplyResult.getValue());
	}
}