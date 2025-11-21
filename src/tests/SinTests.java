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
		assertEquals(new RGBColor(0,0,0), myTree.evaluate(0, 1));

		// x = 1, y = 0
		double testVal = 1.0;
		double expected = Math.sin(testVal);
		assertEquals(new RGBColor(expected,expected,expected), myTree.evaluate(testVal, 0));

		// x = -1, y = 0.75
		testVal = -1.0;
		expected = Math.sin(testVal);
		assertEquals(new RGBColor(expected,expected,expected), myTree.evaluate(testVal, 0.75));
		
		// x = 1.5, y = 0
		testVal = 1.5;
		expected = Math.sin(testVal);
		assertEquals(new RGBColor(expected,expected,expected), myTree.evaluate(testVal, 0));
		
		// x = -1.7, y = 0
		testVal = -1.7;
		expected = Math.sin(testVal);
		assertEquals(new RGBColor(expected,expected,expected), myTree.evaluate(testVal, 0));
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
			assertEquals(new RGBColor(expectedPos,expectedPos,expectedPos), myTree.evaluate(randXPos, -1.0));
			
			// y = 0.75
			assertEquals(new RGBColor(expectedNeg,expectedNeg,expectedNeg), myTree.evaluate(randXNeg, 0.75));

			// y = x [0,1]
			assertEquals(new RGBColor(expectedPos,expectedPos,expectedPos), myTree.evaluate(randXPos, randXPos));
			
			// y = x [-1,0]
			assertEquals(new RGBColor(expectedNeg,expectedNeg,expectedNeg), myTree.evaluate(randXNeg, randXNeg));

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