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
import picasso.parser.language.expressions.Tan;
import picasso.parser.language.expressions.Atan;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.AtanToken;

/**
 * Tests for Atan semantic analysis, tokens, and general operation
 * @author Emma Strickland
 */
class AtanTests {

	private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;
    private Atan myTree;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }

    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
        myTree = new Atan(new X());
    }

    @Test
    public void testTanEvaluation() {
    	
    	double test = 0.5;
        assertEquals(new RGBColor(Math.atan(test), Math.atan(test), Math.atan(test)), myTree.evaluate(0.5, -1));
        
        test = -0.5;
        assertEquals(new RGBColor(Math.atan(test), Math.atan(test), Math.atan(test)), myTree.evaluate(-0.5, -1));
        
        test = 0.999;
        assertEquals(new RGBColor(Math.atan(test), Math.atan(test), Math.atan(test)), myTree.evaluate(0.999, -1));
        
        test = 5;
        assertEquals(new RGBColor(Math.atan(test), Math.atan(test), Math.atan(test)), myTree.evaluate(5, -1));
    }
    
    @Test
	public void testIntegers() {

		for (int i = -1; i <= 1; i++) {
			double x = i;
			assertEquals(new RGBColor(Math.atan(x), Math.atan(x), Math.atan(x)), myTree.evaluate(i, -i));
			assertEquals(new RGBColor(Math.atan(x), Math.atan(x), Math.atan(x)), myTree.evaluate(i, i));
		}
	}
	
	@Test
	public void testEvaluation() {
		
		double[] tests = { -.7, -.00001, .000001, .5 };
		
		for (double test : tests) {
			double x = test;
			assertEquals(new RGBColor(Math.atan(x), Math.atan(x), Math.atan(x)), myTree.evaluate(test, -1));
			assertEquals(new RGBColor(Math.atan(x), Math.atan(x), Math.atan(x)), myTree.evaluate(test, test));
		}
	}

    @Test
    public void atanAdditionTests() {
        ExpressionTreeNode e = parser.makeExpression("atan( x )");
        assertEquals(new Atan(new X()), e);

        e = parser.makeExpression("atan( x + y )");
        assertEquals(new Atan(new Addition(new X(), new Y())), e);
        
        e = parser.makeExpression("atan( x ) + atan( y )");
        assertEquals(new Addition( new Atan( new X() ), new Atan( new Y() ) ), e);
    }

    @Test
    public void testToString() {
        ExpressionTreeNode atan = new Atan(new Y());
        assertEquals("Atan(y)", atan.toString());
    }

    @Test
    public void testEquals() {
        ExpressionTreeNode same = new Atan(new X());
        ExpressionTreeNode diff = new Atan(new Y());
        ExpressionTreeNode tan = new Tan(new X());

        assertEquals(myTree, myTree);
        assertEquals(same, myTree);

        assertNotEquals(myTree, diff);
        assertNotEquals(diff, same);
        assertNotEquals(myTree,tan);
    }

    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "atan(x)";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new AtanToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testTanRandomValues() {
        Atan myTree = new Atan(new X());
    
        for (int i = 0; i < 10; i++) {
        double rand = Math.random() * 10;
        double expected = Math.atan(rand);
        
        assertEquals(new RGBColor(expected, expected, expected), 
                     myTree.evaluate(rand, -1));
        }
    }
    
}
