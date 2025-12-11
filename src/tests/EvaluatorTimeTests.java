package tests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

import picasso.model.Pixmap;
import picasso.view.commands.Evaluator;
import picasso.parser.ExpressionTreeGenerator;
import java.awt.Color;

/**
 * Tests the Evaluator correctly passes time to expressions
 * 
 * @author Anh Nhu
 */

public class EvaluatorTimeTests {

	private Evaluator evaluator;
	private Pixmap pix;
	private ExpressionTreeGenerator parser;
	
	@BeforeEach
	public void setUp() {
		evaluator = new Evaluator();
		pix = new Pixmap(5,5);
		parser = new ExpressionTreeGenerator();
	}
	
	@Test
	public void testEvaluatorPassesTime() {
		evaluator.setExpression("t");
		
		evaluator.setTime(0);
		evaluator.execute(pix);
		Color c0 = pix.getColor(2,2);
		
		evaluator.setTime(1);
		evaluator.execute(pix);;
		Color c1 = pix.getColor(2, 2);
		
		// colors will need to be different if passed correctly
		assertNotEquals(c0.getRed(), c1.getRed());
		
	}
	
	@Test
	public void testEvaluatorHandlesTInComplexExpress() {
		evaluator.setExpression("sin(x+t)");

		evaluator.setTime(0);
		evaluator.execute(pix);
		Color c0 = pix.getColor(2,2);
		
		evaluator.setTime(1);
		evaluator.execute(pix);;
		Color c1 = pix.getColor(2, 2);
		
		// colors will need to be different if passed correctly
		assertNotEquals(c0.getRed(), c1.getRed());
	}
}
