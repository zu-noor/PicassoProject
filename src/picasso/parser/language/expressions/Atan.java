package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the arctangent (atan) function in the Picasso language.
 * * @author Emma Strickland
 */
public class Atan extends UnaryFunction {

	/**
	 * Create a tangent expression tree that takes as a parameter the given expression
	 * * @param param the expression to calculate the tangent of
	 */
	public Atan(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the tangent of
	 * the function's parameter.
	 * * @return the color from evaluating the tangent of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		
		// Apply Math.tan to each component (red, green, blue)
		double red = Math.atan(result.getRed());
		double green = Math.atan(result.getGreen());
		double blue = Math.atan(result.getBlue());

		return new RGBColor(red, green, blue);
	}
	
}
