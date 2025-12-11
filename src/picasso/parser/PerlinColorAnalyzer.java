package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinColor;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the PerlinColor function
 * 
 * @author Emma Strickland
 */

public class PerlinColorAnalyzer implements SemanticAnalyzerInterface {

	/**
	 * Parses expression tokens into the expression tree for the PerlinColor function
	 * @param tokens
	 * @return PerlinColor object for given parameters
	 * @see picasso.parser.SemanticAnalyzerInterface#generateExpressionTree(java.util.Stack)
	 */
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop();
		ExpressionTreeNode x = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		ExpressionTreeNode y = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

		return new PerlinColor(x, y);
	}
}
