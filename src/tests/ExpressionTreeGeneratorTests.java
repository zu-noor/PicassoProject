package tests;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Stack;

import org.junit.jupiter.api.BeforeAll;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.functions.FloorToken;
import picasso.parser.tokens.operations.*;

/**
 * Tests of creating an expression tree from a string expression. Will have
 * compiler errors until some code is created.
 * 
 * @author Sara Sprenkle
 * 
 */
public class ExpressionTreeGeneratorTests {

	private static ExpressionTreeGenerator parser;

	/**
	 * Gets the one ExpressionTreeGenerator to use for all the generation.
	 * Generating a new ExpressionTreeGenerator every time shouldn't be necessary,
	 * since the SemanticAnalyzer is always the same.
	 * 
	 * @throws Exception
	 */
	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@Test
	public void constantExpressionTests() {
		ExpressionTreeNode e = parser.makeExpression("[1,-1, 1]");
		assertEquals(new RGBColor(1, -1, 1), e);
	}

	@Test
	public void variableExpressionTests() {
		ExpressionTreeNode e = parser.makeExpression("x");
		assertEquals(new X(), e);
	}

	@Test
	public void additionExpressionTests() {
		ExpressionTreeNode e = parser.makeExpression("x + y");
		assertEquals(new Addition(new X(), new Y()), e);

		// no spaces!
		e = parser.makeExpression("x+y");
		assertEquals(new Addition(new X(), new Y()), e);

		e = parser.makeExpression("[1,.3,-1] + y");
		assertEquals(new Addition(new RGBColor(1, .3, -1), new Y()), e);

		e = parser.makeExpression("x + y + [ -.51, 0, 1]");
		assertEquals(new Addition(new Addition(new X(), new Y()), new RGBColor(-.51, 0, 1)), e);
	}

	@Test
	public void parenthesesExpressionTests() {
		ExpressionTreeNode e = parser.makeExpression("( x + y )");
		assertEquals(new Addition(new X(), new Y()), e);

		e = parser.makeExpression("( x + (y + [ 1, 1, 1] ) )");
		assertEquals(new Addition(new X(), new Addition(new Y(), new RGBColor(1, 1, 1))), e);
	}

	@Test
	public void arithmeticStackTests() {
		
		Stack<Token> stack = parser.infixToPostfix("x + y * x");

		Stack<Token> expected = new Stack<>();
		expected.push(new IdentifierToken("x"));
		expected.push(new IdentifierToken("y"));
		expected.push(new IdentifierToken("x"));
		expected.push(new StarToken());
		expected.push(new PlusToken());

		assertEquals(expected, stack);
	}
	
	@Test
	public void orderOfOperationsTests() {
		
		// test 1: subtraction and modulo operators
		Stack<Token> stack1 = parser.infixToPostfix("x - y % x");
		
		Stack<Token> expected = new Stack<>();
		expected.push(new IdentifierToken("x"));
		expected.push(new IdentifierToken("y"));
		expected.push(new IdentifierToken("x"));
		expected.push(new ModToken());
		expected.push(new MinusToken());

		assertEquals(expected, stack1);
		
		// test 2: parenthesis
		Stack<Token> stack2 = parser.infixToPostfix("( x - y ) % y");
		// postfix: % y ( - y x )
		
		Stack<Token> expected2 = new Stack<>();
		
		expected2.push(new IdentifierToken("x"));
		expected2.push(new IdentifierToken("y"));
		expected2.push(new MinusToken());
		expected2.push(new IdentifierToken("y"));
		expected2.push(new ModToken());
		

		assertNotEquals(stack2, stack1); // parenthesis change the stack
		assertEquals(expected2, stack2); // parenthesis stack is as expected
		
		// test 3: exponentiation and addition
		Stack<Token> stack3 = parser.infixToPostfix("x - y % x ^ x");
		// postfix: - % ^ x x y x
		
		Stack<Token> expected3 = new Stack<>();
		expected3.push(new IdentifierToken("x"));
		expected3.push(new IdentifierToken("y"));
		expected3.push(new IdentifierToken("x"));
		expected3.push(new IdentifierToken("x"));
		expected3.push(new CaretToken());
		expected3.push(new ModToken());
		expected3.push(new MinusToken());
		
		assertEquals(expected3, stack3);
		
		// test 4: floor function
		Stack<Token> stack4 = parser.infixToPostfix("x + floor(y - x * y)");
		// postfix: + floor - * y x y x
		
		Stack<Token> expected4 = new Stack<>();
		expected4.push(new IdentifierToken("x"));
		expected4.push(new IdentifierToken("y"));
		expected4.push(new IdentifierToken("x"));
		expected4.push(new IdentifierToken("y"));
		expected4.push(new StarToken());
		expected4.push(new MinusToken());
		expected4.push(new FloorToken());
		expected4.push(new PlusToken());
		
		assertEquals(expected4, stack4);
		
		
		// TODO test with multi-argument function with an input that contains arithmetic - Emma
	}

	@Test
	public void floorFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("floor( x )");
		assertEquals(new Floor(new X()), e);

		e = parser.makeExpression("floor( x + y )");
		assertEquals(new Floor(new Addition(new X(), new Y())), e);
	}

}
