package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.SinToken;

/**
 * Tests the Sin unary function, its tokenization, and parsing.
 * 
 * @author Zuhaira Noor
 */
public class SinTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private Sin myTree;

	private static final double ERROR_TOLERANCE = 1e-7;

	/**
	 * Just need to get the expression tree generator once.
	 */
	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
		myTree = new Sin(new X());
	}

	/**
	 * Checks that Sin evaluates correctly at simple x-values and that all 
	 * three color channels are the same and equal to Math.sin(x).
	 * 
	 */
	@Test
	public void testBasicSinEvaluation() {

		// x = 0, y = 1 --> sin(0) = 0
		RGBColor result = myTree.evaluate(0, 1);
		assertEquals(0.0, result.getRed(), ERROR_TOLERANCE);
		assertEquals(0.0, result.getGreen(), ERROR_TOLERANCE);
		assertEquals(0.0, result.getBlue(), ERROR_TOLERANCE);

		// x = 1, y = 0
		double testVal = 1.0;
		result = myTree.evaluate(testVal, 0);
		double expected = Math.sin(testVal);
		assertEquals(expected, result.getRed(), ERROR_TOLERANCE);
		assertEquals(expected, result.getGreen(), ERROR_TOLERANCE);
		assertEquals(expected, result.getBlue(), ERROR_TOLERANCE);

		// x = -1, y = 0.75
		testVal = -1.0;
		result = myTree.evaluate(testVal, 0.75);
		expected = Math.sin(testVal);
		assertEquals(expected, result.getRed(), ERROR_TOLERANCE);
		assertEquals(expected, result.getGreen(), ERROR_TOLERANCE);
		assertEquals(expected, result.getBlue(), ERROR_TOLERANCE);
		
		// x = 1.5, y = 0
		testVal = 1.5;
		result = myTree.evaluate(testVal, 0);
		expected = Math.sin(testVal);
		assertEquals(expected, result.getRed(), ERROR_TOLERANCE);
		assertEquals(expected, result.getGreen(), ERROR_TOLERANCE);
		assertEquals(expected, result.getBlue(), ERROR_TOLERANCE);
		
		// x = -1.7, y = 0
		testVal = -1.7;
		result = myTree.evaluate(testVal, 0);
		expected = Math.sin(testVal);
		assertEquals(expected, result.getRed(), ERROR_TOLERANCE);
		assertEquals(expected, result.getGreen(), ERROR_TOLERANCE);
		assertEquals(expected, result.getBlue(), ERROR_TOLERANCE);
	}

	/**
	 * More random x-values between -1 and 1 and checking that y does not affect the result
	 * (since Sin is only of x here).
	 */
	@Test
	public void testSinEvaluationRandomXVals() {

		for (int i=0; i < 10; i++) {
			Random rand = new Random();
			double randXPos = rand.nextDouble();
			double randXNeg = rand.nextDouble() * -1;
			
			double expectedPos = Math.sin(randXPos);
			double expectedNeg = Math.sin(randXNeg);
			

			// y = -1
			RGBColor r1 = myTree.evaluate(randXPos, -1.0);
			assertEquals(expectedPos, r1.getRed(), ERROR_TOLERANCE);
			assertEquals(expectedPos, r1.getGreen(), ERROR_TOLERANCE);
			assertEquals(expectedPos, r1.getBlue(), ERROR_TOLERANCE);
			
			// y = 0.75
			RGBColor r2 = myTree.evaluate(randXNeg, 0.75);
			assertEquals(expectedNeg, r2.getRed(), ERROR_TOLERANCE);
			assertEquals(expectedNeg, r2.getGreen(), ERROR_TOLERANCE);
			assertEquals(expectedNeg, r2.getBlue(), ERROR_TOLERANCE);

			// y = x [0,1]
			RGBColor r3 = myTree.evaluate(randXPos, randXPos);
			assertEquals(expectedPos, r3.getRed(), ERROR_TOLERANCE);
			assertEquals(expectedPos, r3.getGreen(), ERROR_TOLERANCE);
			assertEquals(expectedPos, r3.getBlue(), ERROR_TOLERANCE);
			
			// y = x [-1,0]
			RGBColor r4 = myTree.evaluate(randXNeg, randXNeg);
			assertEquals(expectedNeg, r4.getRed(), ERROR_TOLERANCE);
			assertEquals(expectedNeg, r4.getGreen(), ERROR_TOLERANCE);
			assertEquals(expectedNeg, r4.getBlue(), ERROR_TOLERANCE);

		}
	}

	/**
	 * Checks if "sin(x)" parses into the expected expression tree.
	 */
	@Test
	public void testSinFunctionParsing() {
		ExpressionTreeNode etn = parser.makeExpression("sin( x )");
		assertEquals(new Sin(new X()), etn);
	}

	/**
	 * Tests toString() for Sin.
	 */
	@Test
	public void testToString() {
		assertEquals("Sin(x)", myTree.toString());
	}

	/**
	 * Tests equals for Sin: same param, different param, and different function.
	 */
	@Test
	public void testEquals() {
		ExpressionTreeNode same = new Sin(new X());
		ExpressionTreeNode diff = new Sin(new Y());
		ExpressionTreeNode otherFunc = new Floor(new X()); // different unary function

		//true:
		assertEquals(myTree, myTree);
		assertEquals(same, myTree);
		//false:
		assertNotEquals(diff, myTree);
		assertNotEquals(otherFunc, myTree);
		assertNotEquals(diff, otherFunc);
	}

	/**
	 * Tests that "sin(x)" tokenizes into: SinToken, LeftParen, Identifier(x),
	 * RightParen.
	 */
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "sin(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(4, tokens.size());
		assertEquals(new SinToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}