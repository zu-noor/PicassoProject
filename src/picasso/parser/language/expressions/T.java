package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;
/**
 * Represents t in a Picasso expression
 * Supports animation by allowing Evaluator to pass a time parameter
 * 
 * @author Anh Nhu
 * 
 */

public class T extends ExpressionTreeNode {
	/*
	 * @param t the time parameter
	 * @return RGBColor(t,t,t)
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		return new RGBColor(t,t,t);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}
		if (!(obj instanceof T)) {
			return false;
		}
		return true;
	}

	/**
	 * Returns "t", the representation of this variable in Picasso expressions
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "t";
	}

}
