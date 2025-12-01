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
 * Tests for Modulation semantic analysis, tokens, and general operation
 * @author Samuel Wizda
 */
public class ModulationTests {

	private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;
    private Modulation modulate;
    private ExpressionTreeNode mod;
    
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }
    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
        modulate = new Modulation(new X(), new Y());
        mod = new Modulation(new X(), new Y());
    }
    @Test
    public void testZeroEvaluation() {
        assertEquals(new RGBColor(0.0, 0.0, 0.0), modulate.evaluate(1, 1));
    }
    @Test
    public void testBasicFunction() {
    	assertEquals(new RGBColor(1.0,1.0,1.0),modulate.evaluate(3.0,2.0));
    }
    @Test
    public void modFunctionTests() {
        ExpressionTreeNode e = parser.makeExpression("x % y");
        assertEquals(mod, e);
    }
    @Test
    public void testToString() {
        assertEquals("x % y", mod.toString());
    }
    @Test
    public void testEqualsItself() {
    	assertEquals(modulate, modulate);
    	assertEquals(mod, mod);
    }
    @Test
    public void testEqualsSame() {
    	ExpressionTreeNode same = new Modulation(new X(), new Y());
    	assertEquals(mod, same);
    }
    @Test
    public void testEqualsDifferent() {
        ExpressionTreeNode different = new Modulation(new Y(), new X());
        assertNotEquals(mod, different);
    }

    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "x % y";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new IdentifierToken("x"), tokens.get(0));
        assertEquals(new ModToken(), tokens.get(1));
        assertEquals(new IdentifierToken("y"), tokens.get(2));
    }
}
    
