package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the Sine function in the Picasso language.
 * 
 * @author Zuhaira Noor
 */
public class Sin extends UnaryFunction {

	/**
	 * Create a sine expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to find sin of
	 */
	public Sin(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the sine of the function's parameter.
	 * 
	 * @return the color from evaluating the sine of the expression's parameter 
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		double red = Math.sin(result.getRed());
		double green = Math.sin(result.getGreen());
		double blue = Math.sin(result.getBlue());
		
		return new RGBColor(red, green, blue);
	}

}
