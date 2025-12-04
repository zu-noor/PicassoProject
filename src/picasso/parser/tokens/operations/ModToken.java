package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;

/**
 * Represents the mod sign token
 * 
 * @author Anh Nhu
 * @author Emma Strickland edited for order of operations
 */
public class ModToken extends OperatorToken implements OperationInterface {
	public ModToken() {
		super(CharConstants.MOD, MULTIPLY_OR_DIVIDE);
	}

}
