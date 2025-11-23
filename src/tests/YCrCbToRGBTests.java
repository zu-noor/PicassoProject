package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.YCrCbToRGB;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.YCrCbToRGBToken;

/**
 * Tests the YCrCbToRGB function.
 * 
 * @author Emma Strickland
 */
class YCrCbToRGBTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private YCrCbToRGB myTree;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
		myTree = new YCrCbToRGB(new X());
	}

	@Test
	public void testSimpleCalculations() {

		double x = 0.4;
		assertEquals(new RGBColor(( x * 2.4022 ), ( x * ( -0.3456 - 0.7145 + 1) ), ( x * 2.7710 )), myTree.evaluate(.4, -1));
		
		x = 0.999;
		assertEquals(new RGBColor(( x * 2.4022 ), ( x * ( -0.3456 - 0.7145 + 1) ), ( x * 2.7710 )), myTree.evaluate(.999, -1));
		
		x = -0.7;
		assertEquals(new RGBColor(( x * 2.4022 ), ( x * ( -0.3456 - 0.7145 + 1) ), ( x * 2.7710 )), myTree.evaluate(-.7, -1));
		
		x = 1.5;
		assertEquals(new RGBColor(( x * 2.4022 ), ( x * ( -0.3456 - 0.7145 + 1) ), ( x * 2.7710 )), myTree.evaluate(1.5, 0));
	}
		
	@Test
	public void testIntegers() {

		for (int i = -1; i <= 1; i++) {
			double x = i;
			assertEquals(new RGBColor(( x * 2.4022 ), ( x * ( -0.3456 - 0.7145 + 1) ), ( x * 2.7710 )),
					myTree.evaluate(i, -i));
			assertEquals(new RGBColor(( x * 2.4022 ), ( x * ( -0.3456 - 0.7145 + 1) ), ( x * 2.7710 )),
					myTree.evaluate(i, i));
		}
	}
	
	@Test
	public void testEvaluation() {
		
		double[] tests = { -.7, -.00001, .000001, .5 };
		
		for (double testVal : tests) {
			double x = testVal;
			assertEquals(new RGBColor(( x * 2.4022 ), ( x * ( -0.3456 - 0.7145 + 1) ), ( x * 2.7710 )),
					myTree.evaluate(testVal, -1));
			assertEquals(new RGBColor(( x * 2.4022 ), ( x * ( -0.3456 - 0.7145 + 1) ), ( x * 2.7710 )),
					myTree.evaluate(testVal, testVal));
		}
	}

	@Test
	public void ceilFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("yCrCbToRGB( x )");
		assertEquals(myTree, e);

		e = parser.makeExpression("yCrCbToRGB( x + y )");
		assertEquals(new YCrCbToRGB(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		assertEquals("YCrCbToRGB(x)", myTree.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode same = new YCrCbToRGB(new X());
		ExpressionTreeNode diff = new YCrCbToRGB(new Y());

		assertEquals(myTree, myTree);
		assertEquals(same, myTree);

		assertNotEquals(myTree, diff);
		assertNotEquals(diff, same);

		// should have some more tests, e.g., that another unary function doesn't equal YCrCbToRGB
		
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "yCrCbToRGB(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new YCrCbToRGBToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
