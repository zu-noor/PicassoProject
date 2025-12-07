package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.IdentifierToken;

/**
 * Handles parsing of the assignment operator "=".
 * 
 * @author Zuhaira Noor
 */

public class AssignmentAnalyzer implements SemanticAnalyzerInterface{

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		//AssignmentToken popped from top of stack
		tokens.pop();
		
		//Right-hand side expression tree
		ExpressionTreeNode rightHandSide = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		//Left hand-side identifier
		if (tokens.isEmpty()) {
			throw new ParseException("Assignment is missing a variable on the left-hand side.");
		}
		Token possibleIdentifier = tokens.pop();
		if (!(possibleIdentifier instanceof IdentifierToken)) {
			throw new ParseException("Left-hand side of assignment must be a variable name.");
		}
		IdentifierToken idToken = (IdentifierToken) possibleIdentifier;
		String varName = idToken.getName();
		
		//prevent reassignment of x and y
		if (varName.equals("x") || varName.equals("y")) {
		    throw new ParseException("Cannot assign a new value to " + varName);
		}
		
		//map RHS expression to LHS idToken
		IdentifierAnalyzer.idToExpression.put(varName, rightHandSide);
		
		return rightHandSide;
	}
	
}
