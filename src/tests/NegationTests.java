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
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.language.expressions.operations.Multiplication;
import picasso.parser.language.expressions.operations.Negation;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.BangToken;

/**
 * Tests negation operator functionality
 * 
 * @author Emma Strickland
 */

class NegationTests {
	
	private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;
    private Negation myTree;
    
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }
    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
        myTree = new Negation(new X()); // !x
    }
    
    @Test
    public void testToString() {
        assertEquals("!x", myTree.toString());
    }
    
    @Test
    public void testEqualsDifferent() {
        ExpressionTreeNode starDifferent = new Multiplication(new Y(), new X());
        assertNotEquals(myTree, starDifferent);
    }
    

    @Test
    public void testNegateEvaluation() {
    	
    	double x = 0.5;
        assertEquals(new RGBColor(-x, -x, -x), myTree.evaluate(0.5, -1));
        
        x = -0.5;
        assertEquals(new RGBColor(-x, -x, -x), myTree.evaluate(-0.5, -1));
        
        x = 0.999;
        assertEquals(new RGBColor(-x, -x, -x), myTree.evaluate(0.999, -1));
        
        x = 5;
        assertEquals(new RGBColor(-x, -x, -x), myTree.evaluate(5, -1));
    }
    
    @Test
	public void testIntegers() {

		for (int i = -1; i <= 1; i++) {
			double x = i;
			assertEquals(new RGBColor(-x, -x, -x), myTree.evaluate(i, -i));
			assertEquals(new RGBColor(-x, -x, -x), myTree.evaluate(i, i));
		}
	}
	
	@Test
	public void testEvaluation() {
		
		double[] tests = { -.7, -.00001, .000001, .5 };
		
		for (double test : tests) {
			double x = test;
			assertEquals(new RGBColor(-x, -x, -x), myTree.evaluate(test, -1));
			assertEquals(new RGBColor(-x, -x, -x), myTree.evaluate(test, test));
		}
	}

    @Test
    public void negationAdditionTests() {
        ExpressionTreeNode e = parser.makeExpression("!x");
        assertEquals(new Negation(new X()), e);

        e = parser.makeExpression("!( x + y )");
        assertEquals(new Negation(new Addition(new X(), new Y())), e);
        
        e = parser.makeExpression("!( x ) + !( y )");
        assertEquals(new Addition( new Negation( new X() ), new Negation( new Y() ) ), e);
        
        e = parser.makeExpression("!x + y");
        assertNotEquals(new Addition( new Y() , new Negation( new X() )), e);
    }

    @Test
    public void testEquals() {
        ExpressionTreeNode same = new Negation(new X());
        ExpressionTreeNode diff = new Negation(new Y());
        ExpressionTreeNode notNegated = new X();
        ExpressionTreeNode diffObjectClass = new Addition(new X(), new Y());

        assertEquals(myTree, myTree);
        assertEquals(same, myTree);

        assertNotEquals(myTree, diff);
        assertNotEquals(myTree, notNegated);
        
        boolean diffClass = myTree == diffObjectClass;
        assertFalse(diffClass);
    }

    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "!x";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new BangToken(), tokens.get(0));
        assertEquals(new IdentifierToken("x"), tokens.get(1));
    }

}
