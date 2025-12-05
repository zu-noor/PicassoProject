package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Log;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.LogToken;

/**
 * Tests the Log unary function, its tokenization, and parsing.
 * 
 * @author Zuhaira Noor
 */
public class LogTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private Log myTree;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
		myTree = new Log(new X());
	}

	/**
	 * Test log(1) = 0 for all color components.
	 */
	@Test
	public void testLogOfOne() {
		double x = 1.0;
		RGBColor expected = new RGBColor(Math.log(x), Math.log(x), Math.log(x));

		assertEquals(expected, myTree.evaluate(1.0, -1.0));
	}

	/**
	 * Test log(e) ≈ 1 for all color components.
	 */
	@Test
	public void testLogOfE() {
		double x = Math.E;
		RGBColor expected = new RGBColor(Math.log(x), Math.log(x), Math.log(x));

		assertEquals(expected, myTree.evaluate(x, 0.0));
	}

	/**
	 * Test log on a few simple positive values.
	 */
	@Test
	public void testSimplePositiveValues() {
		double x1 = 0.5;
		RGBColor expected1 = new RGBColor(Math.log(x1), Math.log(x1), Math.log(x1));
		assertEquals(expected1, myTree.evaluate(0.5, -1.0));

		double x2 = 2.0;
		RGBColor expected2 = new RGBColor(Math.log(x2), Math.log(x2), Math.log(x2));
		assertEquals(expected2, myTree.evaluate(2.0, 0.0));
	}

	/**
	 * Test that evaluation only depends on x for Log(X).
	 */
	@Test
	public void testEvaluationConsistencyWithDifferentY() {
		double x = 0.7;
		RGBColor value1 = myTree.evaluate(x, -1.0);
		RGBColor value2 = myTree.evaluate(x, x);

		assertEquals(value1, value2);
	}

	/**
	 * Test behavior near zero from the positive side.
	 */
	@Test
	public void testNearZeroPositive() {
		double x = 1e-6;
		RGBColor expected = new RGBColor(Math.log(x), Math.log(x), Math.log(x));

		assertEquals(expected, myTree.evaluate(x, -1.0));
	}

	/**
	 * Test log(0) returns -Infinity in each component.
	 */
	@Test
	public void testLogOfZero() {
		RGBColor result = myTree.evaluate(0.0, 0.0);

		assertEquals(Double.NEGATIVE_INFINITY, result.getRed());
		assertEquals(Double.NEGATIVE_INFINITY, result.getGreen());
		assertEquals(Double.NEGATIVE_INFINITY, result.getBlue());
	}

	/**
	 * Test log of a negative value returns NaN in each component.
	 */
	@Test
	public void testLogOfNegative() {
		RGBColor result = myTree.evaluate(-0.5, 0.0);

		assertTrue(Double.isNaN(result.getRed()));
		assertTrue(Double.isNaN(result.getGreen()));
		assertTrue(Double.isNaN(result.getBlue()));
	}

	/**
	 * Test parsing "log( x )" into the expected tree.
	 */
	@Test
	public void testParseSimpleLogExpression() {
		ExpressionTreeNode e = parser.makeExpression("log( x )");
		assertEquals(myTree, e);
	}

	/**
	 * Test parsing "log( x + y )" into Log(Addition(X, Y)).
	 */
	@Test
	public void testParseLogWithAddition() {
		ExpressionTreeNode e = parser.makeExpression("log( x + y )");
		assertEquals(new Log(new Addition(new X(), new Y())), e);
	}

	/**
	 * Test the toString representation of Log(X).
	 */
	@Test
	public void testToString() {
		assertEquals("Log(x)", myTree.toString());
	}

	/**
	 * Test equals method for Log trees.
	 */
	@Test
	public void testEquals() {
		ExpressionTreeNode same = new Log(new X());
		ExpressionTreeNode diffParam = new Log(new Y());
		ExpressionTreeNode diffType = new Sin(new X());

		assertEquals(myTree, myTree);
		assertEquals(same, myTree);

		assertNotEquals(myTree, diffParam);
		assertNotEquals(diffParam, same);

		assertNotEquals(myTree, diffType);
	}

	/**
	 * Test that tokenizing "log(x)" produces the correct token sequence.
	 */
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "log(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new LogToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
}
