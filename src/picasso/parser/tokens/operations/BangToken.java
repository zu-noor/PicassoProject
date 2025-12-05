package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;

/**
 * Represents the negate (!) token.
 * 
 * @author Emma Strickland
 */

public class BangToken extends OperatorToken implements OperationInterface {
		public BangToken() {
			super(CharConstants.BANG, NEGATE);
		}



}
