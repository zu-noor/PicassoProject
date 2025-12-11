package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the exp function in the Picasso language.
 * 
 * @author Emma Strickland
 * 
 */
public class Exp extends UnaryFunction {

	/**
	 * Create a exp expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to floor
	 */
	public Exp(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating Euler's number e (base value of
	 * natural logarithms) raised to the power of the parameter
	 * 
	 * @return the color from evaluating e to the power of the parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		double red = Math.exp(result.getRed());
		double green = Math.exp(result.getGreen());
		double blue = Math.exp(result.getBlue());

		return new RGBColor(red, green, blue);
	}
}
