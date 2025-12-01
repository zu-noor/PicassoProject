package tests;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Stack;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.language.expressions.operations.*;
import picasso.parser.tokens.*;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.CosToken;
import picasso.parser.tokens.operations.*;
/**
 * Tests for Subtraction semantic analysis, tokens, and general operation
 * @author Samuel Wizda
 */
public class SubtractionTests {

	private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;
    private Subtraction subtracting;
    private ExpressionTreeNode minus;
    
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }
    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
        subtracting = new Subtraction(new X(), new Y());
        minus = new Subtraction(new X(), new Y());
    }
    @Test
    public void testZeroEvaluation() {
        assertEquals(new RGBColor(0.0, 0.0, 0.0), subtracting.evaluate(0, 0));
    }
    @Test
    public void testBasicFunction() {
    	assertEquals(new RGBColor(0.0,0.0,0.0),subtracting.evaluate(1.0,1.0));
    }
    @Test
    public void minusFunctionTests() {
        ExpressionTreeNode e = parser.makeExpression("x - y");
        assertEquals(minus, e);
    }
    @Test
    public void testToString() {
        assertEquals("x - y", minus.toString());
    }
    @Test
    public void testEqualsItself() {
    	assertEquals(subtracting, subtracting);
    	assertEquals(minus, minus);
    }
    @Test
    public void testEqualsSame() {
    	ExpressionTreeNode same = new Subtraction(new X(), new Y());
    	assertEquals(minus, same);
    }
    @Test
    public void testEqualsDifferent() {
        ExpressionTreeNode different = new Subtraction(new Y(), new X());
        assertNotEquals(minus, different);
    }

    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "x - y";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new IdentifierToken("x"), tokens.get(0));
        assertEquals(new MinusToken(), tokens.get(1));
        assertEquals(new IdentifierToken("y"), tokens.get(2));
    }
}
    
