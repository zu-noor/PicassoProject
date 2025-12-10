/**
 * 
 */
package picasso.parser.language.expressions.operations;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;

/**
 * represents multiplication in picasso language, returning the product of the expression tree's left and right nodes,
 * or the respective tokens within the stack
 * @author Samuel Wizda
 */
public class Multiplication extends ExpressionTreeNode {
	
	private ExpressionTreeNode leftNode;
	private ExpressionTreeNode rightNode;

	/**
	 * constructor for Addition class
	 * @param leftNode
	 * @param rightNode
	 */
	public Multiplication(ExpressionTreeNode leftNode, ExpressionTreeNode rightNode) {
		this.leftNode = leftNode;
		this.rightNode = rightNode;
	}
	
	/**
	 * evaluates red green and blue values upon a given coordinate within Frame
	 * @param x
	 * @param y
	 * @return
	 * @see picasso.parser.language.ExpressionTreeNode#evaluate(double, double)
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		//in the future, have this as a call in an intermediate child class called "OperationTreeNode"\
		// which this class would extend rather than ExpressionTreeNode directly
		RGBColor resultLeft = leftNode.evaluate(x, y, t);
		RGBColor resultRight = rightNode.evaluate(x, y, t);
		double red = resultLeft.getRed() * resultRight.getRed();
		double green = resultLeft.getGreen() * resultRight.getGreen();
		double blue = resultLeft.getBlue() * resultRight.getBlue();

		return new RGBColor(red, green, blue);
	}
	
	/**
	 * equals to use for testing purposes
	 * @param o
	 * @return
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof Multiplication)) return false;
        Multiplication other = (Multiplication) o;
        return this.leftNode.equals(other.leftNode) && this.rightNode.equals(other.rightNode);
    }

    /**
     * toString for testing purposes
     * @return
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return this.leftNode.toString() + " * " + this.rightNode.toString();
    }
}