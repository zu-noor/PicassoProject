package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the clamp function in the Picasso language.
 * 
 * @author Anh Nhu
 * 
 */

public class Clamp extends UnaryFunction {

	/**
	 * Create a clamp expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to clamp
	 */
	public Clamp(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the clamp of
	 * the function's parameter.
	 * 
	 * @return the color from evaluating the clamp of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		return new RGBColor(clampChannel(result.getRed()), 
				clampChannel(result.getGreen()), 
				clampChannel(result.getBlue())
				);
	}
	/**
     * Clamps value into range [-1, 1]
     */
    public static double clampChannel(double v) {
        if (v < -1) {
            return -1;}
        if (v > 1) {
        	return 1;}
        return v;
    }
	
}
