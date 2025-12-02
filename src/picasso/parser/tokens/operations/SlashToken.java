package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;

/**
 * Represents the slash sign token
 * 
 * @author Emma Strickland edited for order of operations
 */
public class SlashToken extends OperatorToken implements OperationInterface {
	public SlashToken() {
		super(CharConstants.SLASH, MULTIPLY_OR_DIVIDE);
	}
}
