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
public abstract class Operation extends ExpressionTreeNode {

	ExpressionTreeNode leftNode;
	ExpressionTreeNode rightNode;
	
	public Operation(ExpressionTreeNode leftNode, ExpressionTreeNode rightNode) {
		this.leftNode = leftNode;
		this.rightNode = rightNode;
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
        if (!(o instanceof Operation)) return false;
        Operation other = (Operation) o;
        return this.leftNode.equals(other.leftNode) && this.rightNode.equals(other.rightNode);
    }

}
