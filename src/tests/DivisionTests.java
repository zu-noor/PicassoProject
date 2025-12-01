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
 * Tests for Division semantic analysis, tokens, and general operation
 * @author Samuel Wizda
 */
public class DivisionTests {

	private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;
    private Division dividing;
    private ExpressionTreeNode divide;
    
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }
    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
        dividing = new Division(new X(), new Y());
        divide = new Division(new X(), new Y());
    }
    @Test
    public void testZeroEvaluation() {
        assertEquals(new RGBColor(0.0, 0.0, 0.0), dividing.evaluate(0, 1));
    }
    /*
    @Test
    public void testZeroDivisor() {
        assertThrows(ArithmeticException.class, () -> {
            dividing.evaluate(1, 0);}, "");
    }
    */
    @Test
    public void testBasicFunction() {
    	assertEquals(new RGBColor(1.0,1.0,1.0),dividing.evaluate(1.0,1.0));
    }
    @Test
    public void divideFunctionTests() {
        ExpressionTreeNode e = parser.makeExpression("x / y");
        assertEquals(divide, e);
    }
    @Test
    public void testToString() {
        assertEquals("x / y", divide.toString());
    }
    @Test
    public void testEqualsItself() {
    	assertEquals(dividing, dividing);
    	assertEquals(divide, divide);
    }
    @Test
    public void testEqualsSame() {
    	ExpressionTreeNode same = new Division(new X(), new Y());
    	assertEquals(divide, same);
    }
    @Test
    public void testEqualsDifferent() {
        ExpressionTreeNode different = new Division(new Y(), new X());
        assertNotEquals(divide, different);
    }

    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "x / y";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new IdentifierToken("x"), tokens.get(0));
        assertEquals(new SlashToken(), tokens.get(1));
        assertEquals(new IdentifierToken("y"), tokens.get(2));
    }
}
    
