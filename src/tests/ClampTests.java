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
import picasso.parser.language.expressions.Clamp;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ClampToken;

/**
 * This tests the clamp function
 * 
 * @author Anh Nhu
 */
class ClampTests {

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
	public void testClampEvaluation() {
		Clamp myTree = new Clamp(new X());
		
		// if it's within range -> unchanged
		assertEquals(new RGBColor(0.3,0.3,0.3), myTree.evaluate(0.3,5));
        assertEquals(new RGBColor(-0.8, -0.8, -0.8), myTree.evaluate(-0.8, 0));

        // if it's above 1 -> clipped to 1
        assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1.5, 0));
        assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(10, 0));

        // if it's below -1 -> clipped to -1
        assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-2.2, 0));
        assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-100, 0));

        // integer
        for (int i = -3; i <= 3; i++) {
            double expected = i;
            if (i > 1) expected = 1;
            if (i < -1) expected = -1;
            assertEquals(new RGBColor(expected, expected, expected), myTree.evaluate(i, i+1));
        }
     
        // check with param returning different RGB
        assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1.0001, 0));
	}
	
	@Test
	public void clampFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("clamp(x)");
        assertEquals(new Clamp(new X()), e);

        e = parser.makeExpression("clamp(x+y)");
	}
	
	 @Test
	    public void testToString() {
	        ExpressionTreeNode clamp = new Clamp(new Y());
	        assertEquals("Clamp(y)", clamp.toString());
	    }
	 
	 @Test
	    public void testEquals() {
	        ExpressionTreeNode clamp = new Clamp(new Y());
	        ExpressionTreeNode clampSame = new Clamp(new Y());
	        ExpressionTreeNode clampDifferent = new Clamp(new X());

	        assertEquals(clamp, clamp);
	        assertEquals(clampSame, clamp);
	        assertNotEquals(clamp, clampDifferent);
	        assertNotEquals(clampDifferent, clampSame);
	    }
	 
	 @Test
	    public void testTokenizeBasicFunctionExpression() {
	        String expression = "clamp(x)";
	        List<Token> tokens = tokenizer.parseTokens(expression);
	        assertEquals(new ClampToken(), tokens.get(0));
	        assertEquals(new LeftParenToken(), tokens.get(1));
	        assertEquals(new IdentifierToken("x"), tokens.get(2));
	        assertEquals(new RightParenToken(), tokens.get(3));
	    }
	}
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
        
        
        
        
        
        
