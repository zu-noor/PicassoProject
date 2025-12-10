package picasso.parser.language.expressions;

import picasso.model.ImprovedNoise;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the PerlinBW function in the picasso language.
 * 
 * @author Emma Strickland
 */
public class PerlinBW extends BinaryFunction {
	
	/**
	 * Create a PerlinBW expression tree that takes two parameters
	 * 
	 * @param left expression
	 * @param right expression
	 */
	public PerlinBW(ExpressionTreeNode exp1, ExpressionTreeNode exp2) {
		super(exp1,  exp2);
	}
	
	/**
	 * Evaluates the perlinBW color values at a given pixel coordinate.
	 * @return the color from evaluating the perlinBW calculation of the expression's parameter 
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor exp1Colors = exp1.evaluate(x, y, t);
		RGBColor exp2Colors = exp2.evaluate(x, y, t);
		
		double red1 = exp1Colors.getRed();
		double red2 = exp2Colors.getRed();
		
		double perlin = ImprovedNoise.noise(red1, red2);
		
		double wrapped = Wrap.wrapChannel(perlin);
		
		
		return new RGBColor(wrapped, wrapped, wrapped) ;
	}

}
