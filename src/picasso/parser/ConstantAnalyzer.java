package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Constant;
import picasso.parser.tokens.NumberToken;
import picasso.parser.tokens.Token;

/**
 * Analyzer for a constant
 * 
 * @author Sara Sprenkle
 * 
 */
public class ConstantAnalyzer implements SemanticAnalyzerInterface {

	private static ConstantAnalyzer singleton;

	public static ConstantAnalyzer getInstance() {
		if (singleton == null) {
			singleton = new ConstantAnalyzer();
		}
		return singleton;
	}

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		NumberToken token = (NumberToken) tokens.pop();

		// Check that the number is a valid number
		double value = token.value();

		return new Constant(value);
	}
}
