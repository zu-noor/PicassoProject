package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Atan;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the atan function.
 * 
 * @author Emma Strickland
 * 
 */
public class AtanAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the "tan" token from the stack

		// Recursively process the next parameter (the expression inside the tan function)
		// We use the singleton instance of SemanticAnalyzer to handle the recursion
		ExpressionTreeNode paramETN = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

		return new Atan(paramETN);
	}
}
