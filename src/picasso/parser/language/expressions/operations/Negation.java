package picasso.parser.language.expressions.operations;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;

/**
 * Represents negation in picasso language.
 * 
 * @author Emma Strickland
 */

public class Negation extends ExpressionTreeNode {

	private ExpressionTreeNode param;
	
	/**
	 * Create a negation expression tree that takes as a parameter the given expression
	 * * @param param the expression to calculate the negation of
	 */
	public Negation(ExpressionTreeNode param) {
		this.param = param;
	}
	
		/**
		 * equals to use for testing purposes
		 * @param o
		 * @return
		 * @see java.lang.Object#equals(java.lang.Object)
		 */
	    @Override
	    public boolean equals(Object o) {
	        if (o == this) {
	        	return true;
	        }
	        
	        if ( !(o instanceof Negation) ) {
	        	return false;
	        }
	        

			if (o.getClass() != this.getClass()) {
				return false;
			}

			Negation other = (Negation) o;

			if (!this.param.equals(other.param)) {
				return false;
			}
			return true;
	    }

	    /**
	     * toString for testing purposes
	     * @return
	     * @see java.lang.Object#toString()
	     */
	    @Override
	    public String toString() {
	        return "!" + param.toString();
	    }
	    

		/**
		 * Evaluates this expression at the given x,y point by evaluating the negation of
		 * the function's parameter.
		 * * @return the color from evaluating the negation of the expression's parameter
		 */
		@Override
		public RGBColor evaluate(double x, double y) {
			RGBColor result = param.evaluate(x, y);
			
			double red = -1 * result.getRed();
			double green = -1 * result.getGreen();
			double blue = -1 * result.getBlue();

			return new RGBColor(red, green, blue);
		}

}
