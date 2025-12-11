package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the ceil function in the Picasso language.
 * 
 * @author Emma Strickland
 * 
 */

public class Ceil extends UnaryFunction {

	/**
	 * Create a ceil expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to floor
	 */
	public Ceil(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the ceiling of
	 * the function's parameter.
	 * 
	 * @return the color from evaluating the ceiling of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		double red = Math.ceil(result.getRed());
		double green = Math.ceil(result.getGreen());
		double blue = Math.ceil(result.getBlue());

		return new RGBColor(red, green, blue);
	}

	
}
