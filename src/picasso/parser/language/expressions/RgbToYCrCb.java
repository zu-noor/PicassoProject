package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the rgbToYCrCb function in the Picasso language.
 * Converts standard RGB to Luminance (Y) and Chrominance (Cb, Cr).
 * 
 * @author Ayman Chowdhury
 * 
 */

public class RgbToYCrCb extends UnaryFunction {

	/**
	 * Create a rgbToYCrCb expression tree that takes as a parameter the given expression
     * 
	 * @param param the expression to convert
	 */
	public RgbToYCrCb(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by converting the color
	 * to YCrCb space.
     * 
	 * @return the color in YCbCr space
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor c = param.evaluate(x, y, t);
		double r = c.getRed();
		double g = c.getGreen();
		double b = c.getBlue();

		double yComp = r * 0.299 + g * 0.587 + b * 0.114;
		double cb = r * -0.1687 + g * -0.3313 + b * 0.5;
		double cr = r * 0.5 + g * -0.4187 + b * -0.0813;

		return new RGBColor(yComp, cb, cr);
	}
}