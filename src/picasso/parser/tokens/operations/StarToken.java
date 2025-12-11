package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;

/**
 * Represents the star sign token
 * 
 * @author Emma Strickland edited for order of operations
 */
public class StarToken extends OperatorToken implements OperationInterface {
	public StarToken() {
		super(CharConstants.STAR, MULTIPLY_OR_DIVIDE);
	}
}
