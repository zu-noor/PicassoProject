package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.operations.Negation;
import picasso.parser.tokens.Token;

/**
 * Handles parsing of the negation operator.
 * 
 * @author Emma Strickland
 */

public class BangAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop();
		ExpressionTreeNode param = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

		return new Negation(param);
	}

}
