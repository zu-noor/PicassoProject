package picasso.parser;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.T;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;

/**
 * Handle an identifier token 
 * 
 * @author Sara Sprenkle
 * @author Anh Nhu add T for time animation
 *
 */
public class IdentifierAnalyzer implements SemanticAnalyzerInterface {

	private static Map<String, ExpressionTreeNode> idToExpression = new HashMap<String, ExpressionTreeNode>();

	static {
		// We always have x and y defined.
		idToExpression.put("x", new X());
		idToExpression.put("y", new Y());
		idToExpression.put("t", new T());

	}
	
    /** 
     * Maps a variable name to an expression. 
     */
    public static void setExpression(String name, ExpressionTreeNode expr) {
        idToExpression.put(name, expr);
    }
	
    /** 
     * Looks up the expression mapped to a variable name. 
     */
    public static ExpressionTreeNode getExpression(String name) {
        return idToExpression.get(name);
    }

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		IdentifierToken t = (IdentifierToken) tokens.pop();
		String id = t.getName();
		ExpressionTreeNode mapped = idToExpression.get(id);
		if (mapped != null) {
			return mapped;
		}

		// TODO : What should we do if we don't recognize the identifier?
		// Is that an error? Or, could there a valid reason?
		// We will treat this as a parse error because it means user tried to put in a variable without anything assigned to it.
		throw new ParseException("Unrecognized identifier: " + id);
	}

}
