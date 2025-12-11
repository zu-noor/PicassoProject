package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinBW;
import picasso.parser.language.expressions.PerlinColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.PerlinColorToken;

/**
 * Tests perlinColor function
 * 
 * @author Emma Strickland
 */
class PerlinColorTest {
	
	private Tokenizer tokenizer;
	private static ExpressionTreeGenerator parser;
	private PerlinColor perlin;

	
	@BeforeAll
	static void beforeAll() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void beforeEach() throws Exception {
		tokenizer = new Tokenizer();
		perlin = new PerlinColor(new X(), new Y());
	}
	
	@Test
	void changesWithInput() {
		RGBColor c1 = perlin.evaluate(0, 0);
		RGBColor c2 = perlin.evaluate(0.8,  -0.5);
		
		boolean allSame = false;
		
		// check if reds are the same
		boolean redSame = false;
		if( c1.getRed() == c2.getRed() ) {
			redSame = true;
		}
		
		// check if greenss are the same
		boolean greenSame = false;
		if( c1.getGreen() == c2.getGreen() ) {
			greenSame = true;
		}
		
		// check if blue are the same
		boolean blueSame = false;
		if( c1.getBlue() == c2.getBlue() ) {
			blueSame = true;
		}
		
		if( blueSame && greenSame && redSame ) {
			allSame = true;
		}
		
		assertFalse(allSame);
	}
	
	@Test
    public void testInRangeWithSmallXYRange() {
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
    		}
    	}
    }
	
	@Test
    public void testToString() {
        assertEquals("PerlinColor(x, y)", perlin.toString());
    }
	
	@Test
    public void testTokenizeBasicFunctionExpression() {
        String expression = "perlinColor(x, y)";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(new PerlinColorToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new CommaToken(), tokens.get(3));
        assertEquals(new IdentifierToken("y"), tokens.get(4));
        assertEquals(new RightParenToken(), tokens.get(5));
        
    }
	
	
	@Test
    public void testEquals() {
        ExpressionTreeNode same = new PerlinColor(new X(), new Y());
        ExpressionTreeNode diff = new PerlinColor(new Y(), new X());
        ExpressionTreeNode BW = new PerlinBW(new X(), new Y());

        assertEquals(perlin, perlin);
        assertEquals(same, perlin);

        assertNotEquals(perlin, diff);
        assertNotEquals(diff, same);
        assertNotEquals(perlin,BW);
        
        // params must be the same
        ExpressionTreeNode firstDiff = new PerlinColor( new Y(), new Y() );
        ExpressionTreeNode bothDiff = new PerlinColor( new Addition( new Y(), new X()), new Addition( new Y(), new X()));
        ExpressionTreeNode secondDiff = new PerlinColor( new X(), new X() );
        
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

        e = parser.makeExpression("perlinColor(x + y, x)");
        assertEquals(new PerlinColor(new X(), new Addition(new X(), new Y())), e);
        
        e = parser.makeExpression("perlinColor(x, y) + perlinColor(y, x)");
        assertEquals(new Addition( new PerlinColor( new Y(), new X() ), new PerlinColor( new X(), new Y()) ), e);
	}

}
