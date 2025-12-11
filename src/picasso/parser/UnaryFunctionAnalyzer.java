package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Abstract class that parses a function that takes one expression as a parameter.
 * 
 * @author Sara Sprenkle
 * 
 */
public abstract class UnaryFunctionAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public abstract ExpressionTreeNode generateExpressionTree(
			Stack<Token> tokens);

}
