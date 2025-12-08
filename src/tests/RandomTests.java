package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Random;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.RandomToken;

/**
 * Tests the Random() function, its tokenization, and parsing.
 *
 * @author Zuhaira Noor
 */
public class RandomTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private Random myTree;

	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
		myTree = new Random();
	}

	/**
	 * Test that a single Random node always evaluates to the same color for all (x, y) values.
	 */
	@Test
	public void testRandomConstantOverXY() {

		RGBColor c1 = myTree.evaluate(-1.0, -1.0);
		RGBColor c2 = myTree.evaluate(-0.5, 0.75);
		RGBColor c3 = myTree.evaluate(0.0, 0.0);
		RGBColor c4 = myTree.evaluate(0.9, -0.3);
		RGBColor c5 = myTree.evaluate(1.0, 1.0);

		// All x and y values must return the same color
		assertEquals(c1, c2);
		assertEquals(c2, c3);
		assertEquals(c3, c4);
		assertEquals(c4, c5);
	}

	/**
	 * Test that the color produced by random() is within the range [-1, 1] for each component.
	 */
	@Test
	public void testRandomColorWithinRange() {

		RGBColor c = myTree.evaluate(0.2, -0.6);

		assertTrue(c.getRed()   >= RGBColor.COLOR_MIN && c.getRed()   <= RGBColor.COLOR_MAX);
		assertTrue(c.getGreen() >= RGBColor.COLOR_MIN && c.getGreen() <= RGBColor.COLOR_MAX);
		assertTrue(c.getBlue()  >= RGBColor.COLOR_MIN && c.getBlue()  <= RGBColor.COLOR_MAX);
	}

	/**
	 * Test that the expression produced by the parser for "random()" is a Random node.
	 */
	@Test
	public void testRandomParsing() {
		ExpressionTreeNode etn = parser.makeExpression("random()");
		assertTrue(etn instanceof Random);
	}

	/**
	 * Test that multiple Random nodes are possible in one expression and that each node
	 * is constant over (x,y).
	 */
	@Test
	public void testMultipleRandomNodesEachConstant() {
		Random r1 = new Random();
		Random r2 = new Random();

		RGBColor r1c1 = r1.evaluate(-0.1, 0.2);
		RGBColor r1c2 = r1.evaluate(0.9, -0.9);
		RGBColor r2c1 = r2.evaluate(0.5, 0.5);
		RGBColor r2c2 = r2.evaluate(-0.7, 0.3);

		// Each node must be individually constant
		assertEquals(r1c1, r1c2);
		assertEquals(r2c1, r2c2);
		
		assertNotEquals(r1c1,r2c1);
	}

	/**
	 * Test a more complex expression involving random().
	 */
	@Test
	public void testRandomInLargerExpression() {
		ExpressionTreeNode e = parser.makeExpression("random()+x");
		// Evaluate at two different x values
		RGBColor a = e.evaluate(-0.5, 0.0);
		RGBColor b = e.evaluate(0.8, 0.0);

		// The results should be different (due to x being different)
		assertNotEquals(a, b);
	}

	/**
	 * Test the toString() representation of Random.
	 */
	@Test
	public void testToString() {
		ExpressionTreeNode r = new Random();
		assertEquals("Random()", r.toString());
	}

	/**
	 * Test that "random()" produces the correct token sequence.
	 */
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "random()";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(3, tokens.size());
		assertEquals(new RandomToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new RightParenToken(), tokens.get(2));
	}

}
