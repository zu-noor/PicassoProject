package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageClip;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.StringToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.functions.ImageClipToken;

/**
 * This tests the imageClip function
 * 
 * @author Samuel Wizda
 */
class ImageClipTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private ImageClip clipper;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
		
	}
	
	@Test
	public void defaultExpression() {
		clipper = new ImageClip(new Image("PinkSmoke.png"),parser.makeExpression("x"),parser.makeExpression("y"));
		ExpressionTreeNode unclipped = parser.makeExpression("\"PinkSmoke.png\"");
		for (double x = -1; x<1; x+=0.1) {
			for (double y = -1; y<1; y+=0.1) {
				assertEquals(clipper.evaluate(x, y).getRed(), unclipped.evaluate(y, x).getRed(),0.1);
				assertEquals(clipper.evaluate(x, y).getGreen(), unclipped.evaluate(y, x).getGreen(),0.1);
				assertEquals(clipper.evaluate(x, y).getBlue(), unclipped.evaluate(y, x).getBlue(),0.1);
				//each point should have the same RGB value when the given expressions are "x" and "y".
			}
		}
	}

	@Test
	public void testImageWrapEvaluationH() {

		// tests that imageClip properly extends over the x axis given this expression
		clipper = new ImageClip(new Image("Vortex.jpg"),parser.makeExpression("x+x"),parser.makeExpression("y"));
		for (double i = -1; i<1; i += 0.1) {
			assertEquals(clipper.evaluate(-1, i).getRed(), clipper.evaluate(-0.5, i).getRed(),0.01);
			assertEquals(clipper.evaluate(-1, i).getGreen(), clipper.evaluate(-0.5, i).getGreen(),0.01);
			assertEquals(clipper.evaluate(-1, i).getBlue(), clipper.evaluate(-0.5, i).getBlue(),0.01);
			assertEquals(clipper.evaluate(1, i).getRed(), clipper.evaluate(0.5, i).getRed(),0.01);
			assertEquals(clipper.evaluate(1, i).getGreen(), clipper.evaluate(0.5, i).getGreen(),0.01);
			assertEquals(clipper.evaluate(1, i).getBlue(), clipper.evaluate(0.5, i).getBlue(),0.01);
		}
	}
	
	@Test
	public void testImageWrapEvaluationV() {

		// tests that imageClip properly extends over the y axis given this expression
		clipper = new ImageClip(new Image("flyingcarpet.jpg"),parser.makeExpression("x"),parser.makeExpression("y+y"));
		for (double i = -1; i<1; i += 0.1) {
			assertEquals(clipper.evaluate(i, -0.5).getRed(), clipper.evaluate(i,-1).getRed(),0.01);
			assertEquals(clipper.evaluate(i, -0.5).getGreen(), clipper.evaluate(i,-1).getGreen(),0.01);
			assertEquals(clipper.evaluate(i, -0.5).getBlue(), clipper.evaluate(i,-1).getBlue(),0.01);
			assertEquals(clipper.evaluate(i, 0.5).getRed(), clipper.evaluate(i,1).getRed(),0.01);
			assertEquals(clipper.evaluate(i, 0.5).getGreen(), clipper.evaluate(i,1).getGreen(),0.01);
			assertEquals(clipper.evaluate(i, 0.5).getBlue(), clipper.evaluate(i,1).getBlue(),0.01);
		}
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "imageClip(\"Vortex.jpg\",x,y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ImageClipToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new StringToken("Vortex.jpg"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("x"), tokens.get(4));
		assertEquals(new CommaToken(), tokens.get(5));
		assertEquals(new IdentifierToken("y"), tokens.get(6));
	}
}
