package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the natural logarithm function in the Picasso language.
 * * @author Zuhaira Noor
 */
public class Log extends UnaryFunction {

	/**
	 * Create a logarithm expression tree that takes as a parameter the given expression
	 * * @param param the expression to calculate the log of
	 */
	public Log(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the log (base e) of
	 * the function's parameter.
	 * * @return the color from evaluating the log of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		
		// Apply Math.tan to each component (red, green, blue)
		double red = Math.log(result.getRed());
		double green = Math.log(result.getGreen());
		double blue = Math.log(result.getBlue());

		return new RGBColor(red, green, blue);
	}
}