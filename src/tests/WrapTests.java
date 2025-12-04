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
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Wrap;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.WrapToken;

/**
 * This tests the wrap function
 * 
 * @author Anh Nhu
 */
class WrapTests {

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
	public void testWrapEvaluation() {
		Wrap myTree = new Wrap(new X());
		
		// base cases
		assertEquals(new RGBColor(0,0,0), myTree.evaluate(0, 0));      // if 0 -> should be 0
        assertEquals(new RGBColor(1,1,1), myTree.evaluate(1, 0));      // if 1 -> should be 1
        assertEquals(new RGBColor(-1,-1,-1), myTree.evaluate(-1, 0));  // if -1 -> should be -1
        
        // positive larger than 1
        assertEquals(new RGBColor(-0.5, -0.5, -0.5), myTree.evaluate(1.5, 0));  // if 1.5 -> should be -0.5
        assertEquals(new RGBColor(0.3, 0.3, 0.3), myTree.evaluate(2.3, 0));     // if 2.3 -> should be 0.3

        // negative smaller than -1
        assertEquals(new RGBColor(0.3, 0.3, 0.3), myTree.evaluate(-3.7, 0));
        
		// others
        assertEquals(new RGBColor(0,0,0), myTree.evaluate(2.0, 0));
        assertEquals(new RGBColor(0,0,0), myTree.evaluate(-2.0, 0));
        assertEquals(new RGBColor(-0.3,-0.3,-0.3), myTree.evaluate(1.7, 0));
	}
	
	@Test
    public void wrapFunctionTests() {
        ExpressionTreeNode e = parser.makeExpression("wrap(x)");
        assertEquals(new Wrap(new X()), e);

        e = parser.makeExpression("wrap(x+y)");
	}
	
	@Test
    public void testToString() {
        ExpressionTreeNode wrap = new Wrap(new Y());
        assertEquals("Wrap(y)", wrap.toString());
    }
	
	@Test
    public void testEquals() {
        ExpressionTreeNode wrap = new Wrap(new Y());
        ExpressionTreeNode wrapSame = new Wrap(new Y());
        ExpressionTreeNode wrapDifferent = new Wrap(new X());

        assertEquals(wrap, wrap);
        assertEquals(wrapSame, wrap);

        assertNotEquals(wrap, wrapDifferent);
        assertNotEquals(wrapDifferent, wrapSame);
    }

	@Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "wrap(x)";
        List<Token> tokens = tokenizer.parseTokens(expression);
        assertEquals(new WrapToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		