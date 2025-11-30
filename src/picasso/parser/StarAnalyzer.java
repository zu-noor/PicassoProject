package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.operations.Addition;
import picasso.parser.language.expressions.operations.Multiplication;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the star or "multiplication function".
 * 
 * @author Samuel Wizda
 * 
 */
public class StarAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Remove the star token
		ExpressionTreeNode rightNode = SemanticAnalyzer.getInstance().generateExpressionTree(
				tokens);
		ExpressionTreeNode leftNode = SemanticAnalyzer.getInstance().generateExpressionTree(
				tokens);
		return new Multiplication(leftNode, rightNode);
	}

}
