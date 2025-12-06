package picasso.parser.language.expressions;

import picasso.model.ImprovedNoise;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the PerlinBW function in the picasso language.
 * 
 * @author Emma Strickland
 */

public class PerlinColor extends ExpressionTreeNode {

	ExpressionTreeNode exp1;
	ExpressionTreeNode exp2;
	
	/**
	 * Create a PerlinBW expression tree that takes two parameters
	 * 
	 * @param left expression
	 * @param right expression
	 */
	public PerlinColor(ExpressionTreeNode exp1, ExpressionTreeNode exp2) {
		this.exp1 = exp1;
		this.exp2 = exp2;
	}
	
	/**
	 * Evaluates the perlinBW color values at a given pixel coordinate.
	 * @return the color from evaluating the perlinBW calculation of the expression's parameter 
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor exp1Colors = exp1.evaluate(x, y);
		RGBColor exp2Colors = exp2.evaluate(x, y);
		
		double red1 = exp1Colors.getRed();
		double red2 = exp2Colors.getRed();
		
		double red = ImprovedNoise.noise(red1, red2);
		double green = ImprovedNoise.noise(red1 + 50, red2 + 10);
		double blue = ImprovedNoise.noise(red1 - 30, red2 + 20);
		
		red = Wrap.wrapChannel(red);
		green = Wrap.wrapChannel(green);
		blue = Wrap.wrapChannel(blue);
		
		
		return new RGBColor(red, green, blue) ;
	}
}
