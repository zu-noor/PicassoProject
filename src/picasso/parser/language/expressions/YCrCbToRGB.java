package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the yCrCbToRGB function in the Picasso language.
 * 
 * @author Emma Strickland
 * 
 */

public class YCrCbToRGB extends UnaryFunction {

	/**
	 * Create a yCrCbToRGB expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to floor
	 */
	public YCrCbToRGB(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by converting the parameter in YUV
	 * to RGB.
	 * 
	 * @return the color from converting to RGB of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		double red = result.getRed() + result.getBlue() * 1.4022;
		double green = result.getRed() + result.getGreen() * -0.3456 + result.getBlue() * -0.7145;
		double blue = result.getRed() + result.getGreen() * 1.7710;

		return new RGBColor(red, green, blue);
	}
	
}
