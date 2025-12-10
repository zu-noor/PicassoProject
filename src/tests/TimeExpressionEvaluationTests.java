package tests;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;

/**
 * Tests that all expressions behave correctly with time-based evaluation
 * 
 * @author Anh Nhu
 */
public class TimeExpressionEvaluationTests {

	private ExpressionTreeGenerator parser;
	
	@BeforeEach
    public void setUp() {
        parser = new ExpressionTreeGenerator();
    }

    @Test
    public void testExpressionChangesWithTime() {
        ExpressionTreeNode tree = parser.makeExpression("sin(x + t)");

        RGBColor c0 = tree.evaluate(0, 0, 0);     // t is 0
        RGBColor c1 = tree.evaluate(0, 0, 1);     // t is 1
        
        assertNotEquals(c0.getRed(), c1.getRed());
    }

    @Test
    public void testExpressionWithoutTStaysSame() {
        ExpressionTreeNode tree = parser.makeExpression("sin(x)");

        RGBColor c0 = tree.evaluate(0, 0, 0);
        RGBColor c1 = tree.evaluate(0, 0, 1);
        RGBColor c2 = tree.evaluate(0, 0, 200);

        assertEquals(c0.getRed(), c1.getRed(), 0.0001);
        assertEquals(c1.getRed(), c2.getRed(), 0.0001);
    }
    
    @Test
    public void testBinaryOperationUsesTime() {
        ExpressionTreeNode tree = parser.makeExpression("t + x");

        RGBColor c0 = tree.evaluate(1, 0, 0);   // t + x = 0 + 1 = 1
        RGBColor c1 = tree.evaluate(1, 0, 1);   // t + x = 1 + 1 = 2

        assertEquals(1, c0.getRed(), 0.0001);
        assertEquals(2, c1.getRed(), 0.0001);
    }
}
