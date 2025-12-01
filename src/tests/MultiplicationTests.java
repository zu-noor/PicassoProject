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
 * Tests for Multiplication semantic analysis, tokens, and general operation
 * @author Samuel Wizda
 */
public class MultiplicationTests {

	private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;
    private Multiplication multiply;
    private ExpressionTreeNode times;
    
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }
    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
        multiply = new Multiplication(new X(), new Y());
        times = new Multiplication(new X(), new Y());
    }
    @Test
    public void testZeroEvaluation() {
        assertEquals(new RGBColor(0.0, 0.0, 0.0), multiply.evaluate(0, 1.0));
    }
    @Test
    public void testBasicFunction() {
    	assertEquals(new RGBColor(2.0,2.0,2.0),multiply.evaluate(1.0,2.0));
    }
    @Test
    public void testToString() {
        assertEquals("x * y", times.toString());
    }
    @Test
    public void testEqualsItself() {
    	assertEquals(multiply, multiply);
    	assertEquals(times, times);
    }
    @Test
    public void testEqualsSame() {
    	ExpressionTreeNode starSame = new Multiplication(new X(), new Y());
    	assertEquals(times, starSame);
    }
    @Test
    public void testEqualsDifferent() {
        ExpressionTreeNode starDifferent = new Multiplication(new Y(), new X());
        assertNotEquals(times, starDifferent);
    }
    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "x * y";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new IdentifierToken("x"), tokens.get(0));
        assertEquals(new StarToken(), tokens.get(1));
        assertEquals(new IdentifierToken("y"), tokens.get(2));
    }
}
    
