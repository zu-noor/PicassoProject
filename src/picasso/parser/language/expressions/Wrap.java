package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the wrap function in the Picasso language.
 * 
 * @author Anh Nhu
 * 
 */

public class Wrap extends UnaryFunction {

	/**
	 * Create a wrap expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to wrap
	 */
	public Wrap(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the wrap of
	 * the function's parameter.
	 * 
	 * @return the color from evaluating the wrap of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.wrap(result.getRed());
		double green = Math.wrap(result.getGreen());
		double blue = Math.wrap(result.getBlue());

		return new RGBColor(red, green, blue);
	}

	
}
