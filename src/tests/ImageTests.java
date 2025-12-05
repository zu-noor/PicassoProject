package tests;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Stack;

import org.junit.jupiter.api.BeforeAll;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.functions.FloorToken;
import picasso.parser.tokens.operations.*;

/**
 * Tests of creating an Image from a string expression
 * 
 * @author Samuel Wizda
 * 
 */
public class ImageTests {

	private static ExpressionTreeGenerator parser;

	/**
	 * Gets the one ExpressionTreeGenerator to use for all the generation.
	 * Generating a new ExpressionTreeGenerator every time shouldn't be necessary,
	 * since the SemanticAnalyzer is always the same.
	 * 
	 * @throws Exception
	 */
	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@Test
	public void callImgFiles() {
		Image e = (Image) parser.makeExpression("\"Vortex.jpg\"");
		assertEquals(new RGBColor(1, 1, 1), e.evaluate(0, 0));
		assertEquals(new RGBColor(1, 1, 1), e.evaluate(0, 1));
		assertEquals(new RGBColor(1, 1, 1), e.evaluate(0, -1));
		assertEquals(0.8, e.evaluate(-1, 0).getBlue(),0.1);
	}

	@Test
	public void imgEqualityTest() {
		ExpressionTreeNode a = parser.makeExpression("\"Vortex.jpg\"");
		ExpressionTreeNode b = parser.makeExpression("\"Vortex.jpg\"");
		for (int i = 0; i<50; i++) {
			double randomCoord1 = (double)(Math.random()*3-1);
			double randomCoord2 = (double)(Math.random()*3-1);
			assertEquals((a.evaluate(randomCoord1, randomCoord2)).getBlue(), b.evaluate(randomCoord1, randomCoord2).getBlue(),0.01);
			assertEquals((a.evaluate(randomCoord1, randomCoord2)).getGreen(), b.evaluate(randomCoord1, randomCoord2).getGreen(),0.01);
			assertEquals((a.evaluate(randomCoord1, randomCoord2)).getRed(), b.evaluate(randomCoord1, randomCoord2).getRed(),0.01);
		}
	}

	@Test
	public void floorFunctionTests() {
		ExpressionTreeNode a = parser.makeExpression("floor(\"Vortex.jpg\")");
		ExpressionTreeNode b = new Floor(new Image("Vortex.jpg"));
		for (int i = 0; i<50; i++) {
			double randomCoord1 = (double)(Math.random()*3-1);
			double randomCoord2 = (double)(Math.random()*3-1);
			assertEquals((a.evaluate(randomCoord1, randomCoord2)).getBlue(), b.evaluate(randomCoord1, randomCoord2).getBlue(),0.01);
			assertEquals((a.evaluate(randomCoord1, randomCoord2)).getGreen(), b.evaluate(randomCoord1, randomCoord2).getGreen(),0.01);
			assertEquals((a.evaluate(randomCoord1, randomCoord2)).getRed(), b.evaluate(randomCoord1, randomCoord2).getRed(),0.01);
		}
	}

}
