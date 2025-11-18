package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Tan;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the tangent function.
 * * @author Ayman Chowdhury
 */
public class TanAnalyzer extends UnaryFunctionAnalyzer {

	/**
	 * Generates the expression tree for the tan function.
	 * * @param tokens the stack of tokens in postfix order
	 * @return the ExpressionTreeNode representing the tan function
	 */
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the "tan" token from the stack

		// Recursively process the next parameter (the expression inside the tan function)
		// We use the singleton instance of SemanticAnalyzer to handle the recursion
		ExpressionTreeNode paramETN = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

		return new Tan(paramETN);
	}
}