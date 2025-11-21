/**
 * 
 */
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
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.AbsToken;
import picasso.parser.tokens.functions.FloorToken;

/**
/**
 * Tests for Absolute function 
 * @author Anh Nhu
 */
public class AbsTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	
	/**
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}
	
	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void TestAbsEvaluation() {
		Abs myTree = new Abs(new X());
		
		// testing x's, y's values don't matter
		assertEquals(new RGBColor(0.3, 0.3, 0.3), myTree.evaluate(0.3, 5));
		assertEquals(new RGBColor(2,2,2), myTree.evaluate(-2,9));
		assertEquals(new RGBColor(7.4, 7.4, 7.4), myTree.evaluate(-7.4, 4.7));
		
		// checks integer
		for (int i = -3; i <= 3; i++) {
			assertEquals(new RGBColor(Math.abs(i), Math.abs(i), Math.abs(i)), myTree.evaluate(i,i+1));
			assertEquals(new RGBColor(Math.abs(i), Math.abs(i), Math.abs(i)), myTree.evaluate(i, -i));
		}
		
		// checks floating points
		double[] tests = {-0.9, -0.025, 2.52, 3.9, -6.7};
		
		for (double val : tests) {
            double absVal = Math.abs(val);
            assertEquals(new RGBColor(absVal, absVal, absVal), myTree.evaluate(val, 0));
            assertEquals(new RGBColor(absVal, absVal, absVal), myTree.evaluate(val, val));
        }
    }
	
	@Test
	public void absFunctionTests() {
		//checks the parser
		ExpressionTreeNode e = parser.makeExpression("abs(x)");
		assertEquals(new Abs(new X()), e);
		
		e = parser.makeExpression("abs(x+y)");
		assertEquals(new Abs(new Addition(new X(), new Y())), e);		
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode abs = new Abs(new Y());
		assertEquals("Abs(y)", abs.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode absSame = new Abs(new Y());
		ExpressionTreeNode absDifferent = new Abs(new X());

		assertEquals(abs, abs);
		assertEquals(absSame, abs);

		assertNotEquals(abs, absDifferent);
		assertNotEquals(absDifferent, absSame);
		
		// should have some more tests, e.g., that another unary function doesn't equal Abs
		ExpressionTreeNode floor = new Floor(new Y());
	    assertNotEquals(abs, floor);
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "abs(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new AbsToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
