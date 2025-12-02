package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;

/**
 * Represents the plus sign token
 * 
 * @author Emma Strickland edited for order of operations
 */
public class PlusToken extends OperatorToken implements OperationInterface {
	
	public PlusToken() {
		super(CharConstants.PLUS, ADD_OR_SUBTRACT);
	}
	
}
