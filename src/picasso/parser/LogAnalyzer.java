package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Log;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the log function.
 * * @author Zuhaira Noor
 */
public class LogAnalyzer extends UnaryFunctionAnalyzer {

	/**
	 * Generates the expression tree for the log function.
	 * 
	 * @param tokens the stack of tokens in postfix order
	 * @return the ExpressionTreeNode representing the log function
	 */
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the "log" token from the stack

		// Recursively process the next parameter (the expression inside the log function)
		// We use the singleton instance of SemanticAnalyzer to handle the recursion
		ExpressionTreeNode paramETN = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

		return new Log(paramETN);
	}
}