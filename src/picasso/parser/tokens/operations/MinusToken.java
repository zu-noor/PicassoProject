package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;

/**
 * Represents the minus sign token
 * 
 * @author Emma Strickland edited for order of operations
 */
public class MinusToken extends OperatorToken implements OperationInterface {
	public MinusToken() {
		super(CharConstants.MINUS, ADD_OR_SUBTRACT);
	}
}
