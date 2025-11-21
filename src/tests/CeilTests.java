package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.CeilToken;

/**
 * This tests the ceil function
 * 
 * @author Emma Strickland
 */
class CeilTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private Ceil myTree;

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
		myTree = new Ceil(new X());
	}

	@Test
	public void testCeilEvaluation() {

		// some straightforward tests
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(.4, -1));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(.999, -1));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(-.7, -1));
		assertEquals(new RGBColor(2, 2, 2), myTree.evaluate(1.5, 0));

		for (int i = -1; i <= 1; i++) {
			assertEquals(new RGBColor(i, i, i), myTree.evaluate(i, -i));
			assertEquals(new RGBColor(i, i, i), myTree.evaluate(i, i));
		}

		double[] tests = { -.7, -.00001, .000001, .5 };

		for (double testVal : tests) {
			double ceilOfTestVal = Math.ceil(testVal);
			assertEquals(new RGBColor(ceilOfTestVal, ceilOfTestVal, ceilOfTestVal), myTree.evaluate(testVal, -1));
			assertEquals(new RGBColor(ceilOfTestVal, ceilOfTestVal, ceilOfTestVal),
					myTree.evaluate(testVal, testVal));
		}
	}

	@Test
	public void ceilFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("ceil( x )");
		assertEquals(myTree, e);

		// e = parser.makeExpression("ceil( x + y )");
		 // assertEquals(new Ceil(new Addition(new X(), new Y())), e); // bring outside?
	}

	@Test
	public void testToString() {
		assertEquals("Ceil(x)", myTree.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode same = new Ceil(new X());
		ExpressionTreeNode diff = new Ceil(new Y());

		assertEquals(myTree, myTree);
		assertEquals(same, myTree);

		assertNotEquals(myTree, diff);
		assertNotEquals(diff, same);

		// should have some more tests, e.g., that another unary function doesn't equal
		// Ceil
		ExpressionTreeNode floor = new Floor(new Y());
		assertNotEquals(floor, myTree);
		
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "ceil(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new CeilToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
