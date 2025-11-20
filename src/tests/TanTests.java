package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Tan;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.TanToken;

/**
 * Tests for the Tan function.
 * * @author Ayman Chowdhury
 */
public class TanTests {

    private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }

    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
    }

    @Test
    public void testTanEvaluation() {
        Tan myTree = new Tan(new X());

        // Test 1: tan(0) should be 0
        // x = 0, y = -1
        assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, -1));

        // Test 2: Check a specific double value
        double testVal = 0.5;
        double expectedVal = Math.tan(testVal);
        
        assertEquals(new RGBColor(expectedVal, expectedVal, expectedVal), 
                     myTree.evaluate(testVal, -1));
        
        // Test 3: Check negative input
        double negTest = -0.5;
        double expectedNeg = Math.tan(negTest);
        assertEquals(new RGBColor(expectedNeg, expectedNeg, expectedNeg), 
                     myTree.evaluate(negTest, -1));
    }

    @Test
    public void tanFunctionTests() {
        ExpressionTreeNode e = parser.makeExpression("tan( x )");
        
        assertEquals(new Tan(new X()), e);

        // e = parser.makeExpression("tan( x + y )");
        // assertEquals(new Tan(new Addition(new X(), new Y())), e);
    }

    @Test
    public void testToString() {
        ExpressionTreeNode tan = new Tan(new Y());
        assertEquals("Tan(y)", tan.toString());
    }

    @Test
    public void testEquals() {
        ExpressionTreeNode tan = new Tan(new Y());
        ExpressionTreeNode tanSame = new Tan(new Y());
        ExpressionTreeNode tanDifferent = new Tan(new X());

        assertEquals(tan, tan);
        assertEquals(tanSame, tan);

        assertNotEquals(tan, tanDifferent);
        assertNotEquals(tanDifferent, tanSame);
    }

    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "tan(x)";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new TanToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testTanRandomValues() {
        Tan myTree = new Tan(new X());
    
        for (int i = 0; i < 10; i++) {
        double rand = Math.random() * 10;
        double expected = Math.tan(rand);
        
        assertEquals(new RGBColor(expected, expected, expected), 
                     myTree.evaluate(rand, -1));
    }
    }
    
}