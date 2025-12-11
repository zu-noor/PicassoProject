package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a function that takes 2 arguments
 * 
 * @author Emma Strickland
 */

public abstract class BinaryFunction extends ExpressionTreeNode {
	
	protected final ExpressionTreeNode exp1;
	protected final ExpressionTreeNode exp2;

	public BinaryFunction(ExpressionTreeNode exp1, ExpressionTreeNode exp2) {
		this.exp1 = exp1;
		this.exp2 = exp2;
		
	}

	/**
	 * Returns the string representation of the function
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "(" + exp1 + ", " + exp2 + ")";
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}

		if (!(o instanceof BinaryFunction)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		BinaryFunction bf = (BinaryFunction) o;

		// check if their parameters are equal
		if ( !this.exp1.equals(bf.exp1) || !this.exp2.equals(bf.exp2) ) {
			return false;
		}
		return true;
	}

}
