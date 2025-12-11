package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the Random no-argument function in the Picasso language.
 * 
 * random() chooses a single random color when this node is created and
 * returns the same color, no matter what value of x and y are used to evaluate it, 
 * each time it is called.
 * 
 * @author Zuhaira Noor
 */
public class Random extends ExpressionTreeNode {
	
	private RGBColor randColor;
	
	/**
     * Creates a Random node with a randomly generated color value.
     * Each color component is in the range [-1, 1].
     */
    public Random() {
        double red   = Math.random() * 2 - 1; // range modified from [0,1] to [-1,1]
        double green = Math.random() * 2 - 1;
        double blue  = Math.random() * 2 - 1;

        randColor = new RGBColor(red, green, blue);
    }
	
    /**
     * Returns the same randomly generated color regardless of x and y values.
     * 
     * @return a single randomly generated RGBColor (not dependent on x and y)
     */
    @Override
    public RGBColor evaluate(double x, double y, double t) {
        return randColor;
    }
    
	/**
	 * Returns the string representation of the function as "Random()"
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "Random()";
	}
    
}
