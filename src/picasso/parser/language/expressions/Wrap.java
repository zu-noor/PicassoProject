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
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = param.evaluate(x, y, t);
		return new RGBColor(wrapChannel(result.getRed()), 
				wrapChannel(result.getGreen()), 
				wrapChannel(result.getBlue())
				);
	}
	/**
     * Wrap value into range [-1, 1]
	*/

	 public static double wrapChannel(double v) {
		 // L is the length of the interval (2.0 for [-1, 1])
		 double L = 2.0;  
		 // check if the number is in range
		 if (v <= 1 && v >= -1) {
			 return v;
		 }
		 // subtract minimum bound to move range from (-1,1) to (0,2)
		 v -= -1;
		 
		 // we're dealing with (0,2) range
		 v = v % L;
		 if (v < 0) {
			 v= v+L;
		 }
		 
		 // adding back to move range back from (0,2) to (-1,1)
		 v += -1;
		 return v;
	 	}
	 } 
	


