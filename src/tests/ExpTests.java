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
import picasso.parser.language.expressions.Exp;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ExpToken;

/**
 * Tests the exp function
 * 
 * @author Emma Strickland
 */

class ExpTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private Exp myTree;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
		myTree = new Exp(new X());
	}

	@Test
	public void testSimpleCalculations() {

		double x = 0.4;
		assertEquals(new RGBColor(Math.exp(x), Math.exp(x), Math.exp(x)), myTree.evaluate(.4, -1));
		
		x = 0.999;
		assertEquals(new RGBColor(Math.exp(x), Math.exp(x), Math.exp(x)), myTree.evaluate(.999, -1));
		
		x = -0.7;
		assertEquals(new RGBColor(Math.exp(x), Math.exp(x), Math.exp(x)), myTree.evaluate(-.7, -1));
		
		x = 1.5;
		assertEquals(new RGBColor(Math.exp(x), Math.exp(x), Math.exp(x)), myTree.evaluate(1.5, 0));
	}
		
	@Test
	public void testIntegers() {

		for (int i = -1; i <= 1; i++) {
			double x = i;
			assertEquals(new RGBColor(Math.exp(x), Math.exp(x), Math.exp(x)),
					myTree.evaluate(i, -i));
			assertEquals(new RGBColor(Math.exp(x), Math.exp(x), Math.exp(x)),
					myTree.evaluate(i, i));
		}
	}
	
	@Test
	public void testEvaluation() {
		
		double[] tests = { -.7, -.00001, .000001, .5 };
		
		for (double testVal : tests) {
			double x = testVal;
			assertEquals(new RGBColor(Math.exp(x), Math.exp(x), Math.exp(x)),
					myTree.evaluate(testVal, -1));
			assertEquals(new RGBColor(Math.exp(x), Math.exp(x), Math.exp(x)),
					myTree.evaluate(testVal, testVal));
		}
	}

	@Test
	public void ceilExpTests() {
		ExpressionTreeNode e = parser.makeExpression("exp( x )");
		assertEquals(myTree, e);

		e = parser.makeExpression("exp( x + y )");
		assertEquals(new Exp(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		assertEquals("Exp(x)", myTree.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode same = new Exp(new X());
		ExpressionTreeNode diff = new Exp(new Y());
		ExpressionTreeNode logTree = new Log(new X());

		assertEquals(myTree, myTree);
		assertEquals(same, myTree);

		assertNotEquals(myTree, diff);
		assertNotEquals(diff, same);
		
		assertNotEquals(myTree, logTree);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "exp(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ExpToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}

