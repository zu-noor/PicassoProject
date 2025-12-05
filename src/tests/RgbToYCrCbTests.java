package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RgbToYCrCb;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.RgbToYCrCbToken;

/**
 * Tests the RgbToYCrCb function.
 * 
 * @author Ayman Chowdhury
 * 
 */
class RgbToYCrCbTests {

    private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;
    private RgbToYCrCb myTree;
    private static final double DELTA = 0.0001; 

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }

    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
        myTree = new RgbToYCrCb(new X());
    }

    @Test
    public void testSimpleCalculations() {
        RGBColor result = myTree.evaluate(0.4, -1);
        assertEquals(0.4, result.getRed(), DELTA);
        assertEquals(0.0, result.getGreen(), DELTA);
        assertEquals(0.0, result.getBlue(), DELTA);

        result = myTree.evaluate(0.999, -1);
        assertEquals(0.999, result.getRed(), DELTA);
        assertEquals(0.0, result.getGreen(), DELTA);
        assertEquals(0.0, result.getBlue(), DELTA);
        
        result = myTree.evaluate(-0.7, -1);
        assertEquals(-0.7, result.getRed(), DELTA);
        assertEquals(0.0, result.getGreen(), DELTA);
        assertEquals(0.0, result.getBlue(), DELTA);
    }
        
    @Test
    public void testIntegers() {
        for (int i = -1; i <= 1; i++) {
            double x = i;
            RGBColor result = myTree.evaluate(i, -i);
            
            assertEquals(x, result.getRed(), DELTA);
            assertEquals(0.0, result.getGreen(), DELTA);
            assertEquals(0.0, result.getBlue(), DELTA);
        }
    }
    
    @Test
    public void testEvaluation() {
        double[] tests = { -.7, -.00001, .000001, .5 };
        
        for (double testVal : tests) {
            RGBColor result = myTree.evaluate(testVal, testVal);
            
            assertEquals(testVal, result.getRed(), DELTA);
            assertEquals(0.0, result.getGreen(), DELTA);
            assertEquals(0.0, result.getBlue(), DELTA);
        }
    }

    @Test
    public void rgbToYCrCbFunctionTests() {
        ExpressionTreeNode e = parser.makeExpression("rgbToYCrCb( x )");
        assertEquals(myTree, e);

        e = parser.makeExpression("rgbToYCrCb( x + y )");
        assertEquals(new RgbToYCrCb(new Addition(new X(), new Y())), e);
    }

    @Test
    public void testToString() {
        assertEquals("RgbToYCrCb(x)", myTree.toString());
    }

    @Test
    public void testEquals() {
        ExpressionTreeNode same = new RgbToYCrCb(new X());
        ExpressionTreeNode diff = new RgbToYCrCb(new Y());

        assertEquals(myTree, myTree);
        assertEquals(same, myTree);

        assertNotEquals(myTree, diff);
        assertNotEquals(diff, same);
    }

    @Test
    public void testEqualsDifferentType() {
        ExpressionTreeNode myNode = new RgbToYCrCb(new X());
        
        ExpressionTreeNode floorNode = new Floor(new X());
        
        assertNotEquals(myNode, floorNode);
        assertNotEquals(floorNode, myNode);
    }

    @Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "rgbToYCrCb(x)";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new RgbToYCrCbToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testWhiteConversion() {
        RgbToYCrCb whiteTree = new RgbToYCrCb(new picasso.parser.language.expressions.RGBColor(1, 1, 1));
        RGBColor result = whiteTree.evaluate(0, 0); 
        
        assertEquals(1.0, result.getRed(), DELTA);
        assertEquals(0.0, result.getGreen(), DELTA);
        assertEquals(0.0, result.getBlue(), DELTA);
    }

    @Test
    public void testRedConversion() {
        RgbToYCrCb redTree = new RgbToYCrCb(new picasso.parser.language.expressions.RGBColor(1, -1, -1));
        RGBColor result = redTree.evaluate(0, 0);
        
        assertEquals(-0.402, result.getRed(), DELTA);
    }
}