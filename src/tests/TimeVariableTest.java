package tests;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;

/**
 * Tests the time variable (t) in expressions
 * 
 * @author Anh Nhu
 */

public class TimeVariableTest {

	private ExpressionTreeGenerator parser;

	@BeforeEach
    public void setUp() {
        parser = new ExpressionTreeGenerator();
    }

    @Test
    public void testTParsesCorrectly() {
        ExpressionTreeNode tree = parser.makeExpression("t");
        assertNotNull(tree);
    }
    
    @Test
    public void testTEvaluatesToTime() {
        ExpressionTreeNode tree = parser.makeExpression("t");

        RGBColor c0 = tree.evaluate(0, 0, 0);    // t = 0
        RGBColor c05 = tree.evaluate(0, 0, 0.5); // t = 0.5
        RGBColor c1 = tree.evaluate(0, 0, 1);    // t = 1

        assertEquals(0, c0.getRed(), 0.0001);
        assertEquals(0.5, c05.getRed(), 0.0001);
        assertEquals(1, c1.getRed(), 0.0001);

        // make sure that the change in time changes the output, too
        assertNotEquals(c0.getRed(), c1.getRed());
    }

}
