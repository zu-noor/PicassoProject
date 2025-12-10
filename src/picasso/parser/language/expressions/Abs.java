package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the absolute function in the Picasso language.
 * 
 * @author Anh Nhu
 * 
 */
public class Abs extends UnaryFunction {

	/**
	 * Create an absolute expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to absolute
	 */
	public Abs(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the absolute value of
	 * the function's parameter.
	 * 
	 * @return the color from evaluating the absolute of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		double red = Math.abs(result.getRed());
		double green = Math.abs(result.getGreen());
		double blue = Math.abs(result.getBlue());

		return new RGBColor(red, green, blue);
	}

}
