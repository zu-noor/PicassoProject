/**
 * 
 */
package picasso.parser;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageClip;
import picasso.parser.language.expressions.ImageWrap;
import picasso.parser.tokens.Token;


/**
 * Handles parsing the imageClip function
 * 
 * @author Samuel Wizda
 */
public class ImageClipAnalyzer implements SemanticAnalyzerInterface {
	
	/**
	 * 
	 * @param tokens
	 * @return ImageClip object for given parameters
	 * @see picasso.parser.SemanticAnalyzerInterface#generateExpressionTree(java.util.Stack)
	 */
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop();
		ExpressionTreeNode xNode = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		ExpressionTreeNode yNode = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		Image stringNode = (Image) SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		return new ImageClip(stringNode, xNode, yNode);
	}

}
	
