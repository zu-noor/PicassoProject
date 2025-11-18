package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the slash or "division function".
 * 
 * @author Robert C. Duvall
 * @author Sara Sprenkle
 * 
 */
public class SlashAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop();
		// the parameters are the next tokens on the stack.
		// But, they need to be processed
		// TODO: Need to finish.
		return null;
	}

}
