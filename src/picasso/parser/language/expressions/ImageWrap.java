package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the ImageWrap binary function in the Picasso language.
 * 
 * @author Samuel Wizda
 */
public class ImageWrap extends ExpressionTreeNode {

	ExpressionTreeNode xNode;
	ExpressionTreeNode yNode;
	Image imgNode;
	
	
	/**
	 * Create a imageWrap expression tree that takes two parameters
	 * 
	 * @param Image imgNode, left expression, right expression
	 */
	public ImageWrap(Image imgNode, ExpressionTreeNode leftNode, ExpressionTreeNode rightNode) {
		this.xNode = leftNode;
		this.yNode = rightNode;
		this.imgNode = imgNode;
	}

	/**
	 * 
	 * evaluates imageWrap function and returns RGBColor
	 * @return the color from evaluating the sine of the expression's parameter 
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor resultX = xNode.evaluate(x, y);
		RGBColor resultY = yNode.evaluate(x, y);
		double xWrapped = Wrap.wrapChannel(resultX.getRed());
		double yWrapped = Wrap.wrapChannel(resultY.getRed());
		
		return imgNode.evaluate(yWrapped, xWrapped);
	}

}
