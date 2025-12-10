package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Random;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the random() function.
 * 
 * @author Zuhaira Noor
 */
public class RandomAnalyzer implements SemanticAnalyzerInterface {

	/**
	 * Generates the expression tree for the random function.
	 * @param RandomToken
	 * @return Random node
	 */
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the "random" token from the stack

		// random() takes no parameters so just returns a Random node 
		return new Random();
	}
}