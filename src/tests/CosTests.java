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
import picasso.parser.language.expressions.Cos;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.CosToken;

/**
 * Tests for the Cos function.
 * * @author Samuel Wizda
 */
public class CosTests {

    private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;
    private Cos myTree;
    private ExpressionTreeNode cos;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }

    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
        myTree = new Cos(new X());
        cos = new Cos(new Y());
    }

    @Test
    public void testZeroEvaluation() {

        // Test 1: cos(0) should be 1.0
        // x = 0, y = -1
        assertEquals(new RGBColor(1.0, 1.0, 1.0), myTree.evaluate(0, -1));
    }
    @Test
    public void testDoubleInput() {
        // Test 2: Check a specific double value
        double testVal = 0.5;
        double expectedVal = Math.cos(testVal);
        
        assertEquals(new RGBColor(expectedVal, expectedVal, expectedVal), 
                     myTree.evaluate(testVal, -1));
    }
    @Test
    public void testNegInput() {
        // Test 3: Check negative input
        double negTest = -0.5;
        double expectedNeg = Math.cos(negTest);
        assertEquals(new RGBColor(expectedNeg, expectedNeg, expectedNeg), 
                     myTree.evaluate(negTest, -1));
    }
    
    @Test
    public void piInput() {
    	assertEquals(new RGBColor(-1.0, -1.0, -1.0), myTree.evaluate(Math.PI, -1));
    }

    @Test
    public void cosFunctionTests() {
        ExpressionTreeNode e = parser.makeExpression("cos( x )");
        
        assertEquals(myTree, e);
    }

    @Test
    public void testToString() {
        assertEquals("Cos(y)", cos.toString());
    }

    @Test
    public void testEqualsItself() {
    	assertEquals(myTree, myTree);
    	assertEquals(cos, cos);
    }
    @Test
    public void testEqualsSame() {
    	ExpressionTreeNode cosSame = new Cos(new Y());
    	assertEquals(cos, cosSame);
    }
    @Test
    public void testEqualsDifferent() {
        ExpressionTreeNode cosDifferent = new Cos(new X());
        assertNotEquals(cos, cosDifferent);
    }

    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "cos(x)";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new CosToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testCosRandomValues() {

        for (int i = 0; i < 10; i++) {
        double rand = Math.random() * 10;
        double expected = Math.cos(rand);
        
        assertEquals(new RGBColor(expected, expected, expected), 
                     myTree.evaluate(rand, -1));
    }
    }
    
}