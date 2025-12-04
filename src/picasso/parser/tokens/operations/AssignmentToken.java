package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents an equal sign in the Picasso programming language
 * which is used for assignment, e.g. a = x + y.
 * 
 * @author Zuhaira Noor
 */

public class AssignmentToken extends CharToken implements OperationInterface {
	
	/**
	 * Creates an AssignmentToken for the "=" character.
	 */
	public AssignmentToken() {
		super(CharConstants.EQUAL);
	}
	
	/**
	 * Assignment = should have lowest precedence so it is last in postfix.
	 */
	@Override
	public int getOrderOfOperation() {
		return CONSTANT;
	}
	
}