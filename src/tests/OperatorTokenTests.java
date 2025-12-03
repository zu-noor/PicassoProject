package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.CaretToken;
import picasso.parser.tokens.operations.MinusToken;
import picasso.parser.tokens.operations.ModToken;
import picasso.parser.tokens.operations.OperationInterface;
import picasso.parser.tokens.operations.PlusToken;
import picasso.parser.tokens.operations.SlashToken;
import picasso.parser.tokens.operations.StarToken;

/**
 * Test suite that tests the OperatorToken class it's functionality for its child classes
 * 
 * @author Emma Strickland
 */

class OperatorTokenTests {
	
	private static List<Token> tokens;
	private static PlusToken plus;
	private static MinusToken minus;
	private static StarToken multiply;
	private static SlashToken divide;
	private static CaretToken exponent;
	private static ModToken modulo;

	@BeforeAll
	static void setUp() {
	    tokens = new ArrayList<>();

	    plus = new PlusToken();
	    minus = new MinusToken();
	    multiply = new StarToken();
	    divide = new SlashToken();
	    exponent = new CaretToken();
	    modulo = new ModToken();

	    tokens.add(plus);
	    tokens.add(minus);
	    tokens.add(multiply);
	    tokens.add(divide);
	    tokens.add(exponent);
	    tokens.add(modulo);
	}

	

	@Test
	final void testIsConstant() {
		boolean expected = false;
		boolean actual = true;
		for( Token t : tokens ) {
			actual = t.isConstant();
			assertEquals(expected, actual);
		}
	}

	@Test
	final void testIsFunction() {
		boolean expected = false;
		boolean actual = true;
		for( Token t : tokens ) {
			actual = t.isFunction();
			assertEquals(expected, actual);
		}
	}

	@Test
	final void testIsOperator() {
		boolean expected = true;
		boolean actual = false;
		for( Token t : tokens ) {
			actual = t.isOperator();
			assertEquals(expected, actual);
		}
	}

	@Test
	final void testEqualsObject() {
		for( Token a : tokens ) {
			for( Token b : tokens ) {
				if( a != b) {
					assertFalse(a.equals(b));
				} else {
					assertTrue(a.equals(b));
				}
			}
		}
		
		
	}


	@Test
	final void testGetOrderOfOperation() {
		// plus and minus
		int plusMinusExpected;
		int plusActual;
		int minusActual;
		
		plusMinusExpected = OperationInterface.ADD_OR_SUBTRACT;
		plusActual = plus.getOrderOfOperation();
		minusActual = minus.getOrderOfOperation();
		
		assertEquals(plusMinusExpected, plusActual);
		assertEquals(plusMinusExpected, minusActual);
		
		// multiply, divide, and modulo
		int multiplyDivideExpected;
		int multiplyActual;
		int moduloActual;
		int divideActual;
		
		multiplyDivideExpected = OperationInterface.MULTIPLY_OR_DIVIDE;
		multiplyActual = multiply.getOrderOfOperation();
		divideActual = divide.getOrderOfOperation();
		moduloActual = modulo.getOrderOfOperation();
		
		assertEquals(multiplyDivideExpected, multiplyActual);
		assertEquals(multiplyDivideExpected, moduloActual);
		assertEquals(multiplyDivideExpected, divideActual);

		// exponent
		int exponentExpected;
		int exponentActual;
		
		exponentExpected = OperationInterface.EXPONENT;
		exponentActual = exponent.getOrderOfOperation();
		
		assertEquals(exponentExpected, exponentActual);

	}

}
