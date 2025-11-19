/**
 * 
 */
package picasso.parser.language.expressions.operations;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;

/**
 * 
 * @author Samuel Wizda
 */
public class Addition extends ExpressionTreeNode {
	
	private ExpressionTreeNode leftNode;
	private ExpressionTreeNode rightNode;

	public Addition(ExpressionTreeNode leftNode, ExpressionTreeNode rightNode) {
		this.leftNode = leftNode;
		this.rightNode = rightNode;
	}
	
	@Override
	public RGBColor evaluate(double x, double y) {
		//in the future, have this as a call in an intermediate child class called "OperationTreeNode"\
		// which this class would extend rather than ExpressionTreeNode directly
		RGBColor resultLeft = leftNode.evaluate(x, y);
		RGBColor resultRight = rightNode.evaluate(x,y);
		double red = resultLeft.getRed() + resultRight.getRed();
		double green = resultLeft.getGreen() + resultRight.getGreen();
		double blue = resultLeft.getBlue() + resultRight.getBlue();

		return new RGBColor(red, green, blue);
	}
	//TODO: add toString, equals for JUnit testing for week one
}

