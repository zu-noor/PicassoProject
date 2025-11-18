package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.RGBColor;

/**
 * Represents the Tangent function in the Picasso language.
 * * @author Ayman Chowdhury
 */
public class Tan extends UnaryFunction {

	/**
	 * Create a tangent expression tree that takes as a parameter the given expression
	 * * @param param the expression to calculate the tangent of
	 */
	public Tan(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the tangent of
	 * the function's parameter.
	 * * @return the color from evaluating the tangent of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		
		// Apply Math.tan to each component (red, green, blue)
		double red = Math.tan(result.getRed());
		double green = Math.tan(result.getGreen());
		double blue = Math.tan(result.getBlue());

		return new RGBColor(red, green, blue);
	}
}