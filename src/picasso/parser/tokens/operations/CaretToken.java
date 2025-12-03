package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;

/**
 * Represents the caret sign token
 * 
 * @author Anh Nhu
 * @autor Emma Strickland edited for order of operations
 */
public class CaretToken extends OperatorToken implements OperationInterface {
	public CaretToken() {
		super(CharConstants.CARET, EXPONENT);
	}

}
