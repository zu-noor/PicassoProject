package picasso.parser.language.expressions;

import picasso.parser.IdentifierAnalyzer;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a variable
 * 
 * @author Sara Sprenkle
 * @author Zuhaira Noor (modification)
 */
public class Variable extends ExpressionTreeNode {

	private String name;

	public Variable(String name) {
		this.name = name;
	}

	@Override
	public RGBColor evaluate(double x, double y, double t) {
		RGBColor result = IdentifierAnalyzer.idToExpression.get(getName()).evaluate(x,y,t);
		return result;
	}

	public String getName() {
		return name;
	}

}
