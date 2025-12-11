package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.PerlinBWToken;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;

/**
 * Tests perlinBW function
 * 
 * @author Emma Strickland
 */

class PerlinBWTest {

	private static ExpressionTreeGenerator parser;
	private PerlinBW perlin;
	private Tokenizer tokenizer;

	
	@BeforeAll
	static void beforeAll() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void beforeEach() throws Exception {
		perlin = new PerlinBW(new X(), new Y());
		tokenizer = new Tokenizer();
	}
	
	@Test
	final void returnsGrey() {
		// RGB values should be the same to be on greyscale
		RGBColor test = perlin.evaluate(0.25, -0.5);
		
		assertEquals(test.getRed(), test.getGreen());
        assertEquals(test.getGreen(), test.getBlue());
	}
	
	@Test
    public void testInRangeInSmallXYRange() {
		double red;
		double green;
		double blue;
		
    	for (double x = -1; x <= 1; x += 0.5) {
    		for (double y = -1; y <= 1; y += 0.5) {
    			RGBColor c = perlin.evaluate(x,  y);
    			red = c.getRed();
    			green = c.getGreen();
    			blue = c.getBlue();
    			
    			assertTrue( Math.abs(red) <= 1, "Red out of range");
    			assertTrue( Math.abs(green) <= 1, "Green out of range");
    			assertTrue( Math.abs(blue) <= 1, "Blue out of range");
    			
    			assertEquals(red, green, "perlinBW should be greyscale with red = green");
    			assertEquals(green, blue, "perlinBW should be greyscale with green = blue");
    		}
    	}
    }
	
	@Test
    public void testInRangeWithLargeXYRange() {
		double red;
		double green;
		double blue;
		
    	for (double x = -10; x <= 10; x += 2.5) {
    		for (double y = -10; y <= 10; y += 2.5) {
    			RGBColor c = perlin.evaluate(x,  y);
    			red = c.getRed();
    			green = c.getGreen();
    			blue = c.getBlue();
    			
    			assertTrue( Math.abs(red) <= 1, "Red out of range");
    			assertTrue( Math.abs(green) <= 1, "Green out of range");
    			assertTrue( Math.abs(blue) <= 1, "Blue out of range");
    			
    			assertEquals(red, green, "perlinBW should be greyscale with red = green");
    			assertEquals(green, blue, "perlinBW should be greyscale with green = blue");
    		}
    	}
    }
	
	@Test
    public void testToString() {
        assertEquals("PerlinBW(x, y)", perlin.toString());
    }
	
	@Test
    public void testEquals() {
        ExpressionTreeNode same = new PerlinBW(new X(), new Y());
        ExpressionTreeNode diff = new PerlinBW(new Y(), new X());
        ExpressionTreeNode BW = new PerlinColor(new X(), new Y());

        assertEquals(perlin, perlin);
        assertEquals(same, perlin);

        assertNotEquals(perlin, diff);
        assertNotEquals(diff, same);
        assertNotEquals(perlin,BW);
        
        // params must be the same
        ExpressionTreeNode firstDiff = new PerlinBW( new Y(), new Y() );
        ExpressionTreeNode bothDiff = new PerlinBW( new Addition( new Y(), new X()), new Addition( new Y(), new X()));
        ExpressionTreeNode secondDiff = new PerlinBW( new X(), new X() );
        
        assertNotEquals(perlin, firstDiff);
        assertNotEquals(perlin, bothDiff);
        assertNotEquals(perlin, secondDiff);
        
        // not a binary operator
        ExpressionTreeNode addition = new Addition( new X(), new Y());
        
        assertNotEquals(perlin, addition);
    }
	
	@Test
	public void testAdditionWithPerlinBW() {
		ExpressionTreeNode e;

        e = parser.makeExpression("perlinBW(x + y, x)");
        assertEquals(new PerlinBW(new X(), new Addition(new X(), new Y())), e);
        
        e = parser.makeExpression("perlinBW(x, y) + perlinBW(y, x)");
        assertEquals(new Addition( new PerlinBW( new Y(), new X() ), new PerlinBW( new X(), new Y()) ), e);
	}
	
	@Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "perlinBW(x, y)";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new PerlinBWToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new CommaToken(), tokens.get(3));
        assertEquals(new IdentifierToken("y"), tokens.get(4));
        assertEquals(new RightParenToken(), tokens.get(5));
    }

}
