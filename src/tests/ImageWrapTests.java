package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageWrap;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.StringToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.QuoteToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.CeilToken;
import picasso.parser.tokens.functions.ImageWrapToken;
import picasso.parser.language.expressions.operations.Addition;

/**
 * This tests the imageWrap function
 * 
 * @author Samuel Wizda
 */
class ImageWrapTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private ImageWrap wrapper;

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
	public void testImageWrapEvaluation() {

		// some straightforward tests
		wrapper = new ImageWrap(new Image("Vortex.jpg"),parser.makeExpression("x+x"),parser.makeExpression("y"));
		assertEquals(1, wrapper.evaluate(-1, 0).getRed(),0.1);
		assertEquals(1, wrapper.evaluate(-1, 0).getBlue(),0.1);
		assertEquals(1, wrapper.evaluate(-1, 0).getGreen(),0.1);
		assertEquals(1, wrapper.evaluate(1, 0).getRed(),0.1);
		assertEquals(1, wrapper.evaluate(1, 0).getGreen(),0.1);
		assertEquals(1, wrapper.evaluate(1, 0).getBlue(),0.1);
		assertEquals(1, wrapper.evaluate(0, 1).getRed(),0.1);
		assertEquals(1, wrapper.evaluate(0, 1).getGreen(),0.1);
		assertEquals(1, wrapper.evaluate(0, 1).getBlue(),0.1);
		assertTrue(0.2 < wrapper.evaluate(-0.3, 0).getBlue());
		assertTrue(0.5 < wrapper.evaluate(0.4, 0).getRed());
		assertTrue(0.5 < wrapper.evaluate(0.4, 0).getGreen());
		
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "imageWrap(\"Vortex.jpg\",x,y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ImageWrapToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new StringToken("Vortex.jpg"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("x"), tokens.get(4));
		assertEquals(new CommaToken(), tokens.get(5));
		assertEquals(new IdentifierToken("y"), tokens.get(6));
	}
}
