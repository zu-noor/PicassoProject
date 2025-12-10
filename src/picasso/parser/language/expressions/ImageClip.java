package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the ImageClip function in the Picasso language.
 * 
 * @author Samuel Wizda
 */
public class ImageClip extends ExpressionTreeNode {

	ExpressionTreeNode xNode;
	ExpressionTreeNode yNode;
	Image imgNode;
	
	
	/**
	 * Create a imageClip expression tree that takes three parameters
	 * 
	 * @param Image imgNode, left expression, right expression
	 */
	public ImageClip(Image imgNode, ExpressionTreeNode leftNode, ExpressionTreeNode rightNode) {
		this.xNode = leftNode;
		this.yNode = rightNode;
		this.imgNode = imgNode;
	}

	/**
	 * 
	 * evaluates imageClip function and returns RGBColor utilizing Clamp
	 * @return the color from evaluating the sine of the expression's parameter 
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor resultX = xNode.evaluate(x, y, t);
		RGBColor resultY = yNode.evaluate(x, y, t);
		double xClamped = Clamp.clampChannel(resultX.getRed());
		double yClamped = Clamp.clampChannel(resultY.getRed());
		
		return imgNode.evaluate(yClamped, xClamped);
	}

}
