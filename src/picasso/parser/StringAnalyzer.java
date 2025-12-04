package picasso.parser;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.io.File;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.StringToken;
import picasso.parser.tokens.Token;

/**
 * Handle an string token 
 * 
 * @author Samuel Wizda
 *
 */
public class StringAnalyzer implements SemanticAnalyzerInterface {

	static Map<String, ExpressionTreeNode> stringToExpression = new HashMap<String, ExpressionTreeNode>();

	static {
		stringToExpression.put("x", new X());
		stringToExpression.put("y", new Y());
	}

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		StringToken t = (StringToken) tokens.pop();
		String id = t.getName();
		ExpressionTreeNode mapped = stringToExpression.get(id);
		if (mapped != null) {
			return mapped;
		}

		return null;
	}

}
