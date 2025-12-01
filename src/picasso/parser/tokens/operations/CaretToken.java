/**
 * 
 */
package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the caret sign token
 * 
 * @author Anh Nhu
 */
public class CaretToken extends CharToken implements OperationInterface {
	public CaretToken() {
		super(CharConstants.CARET);
	}

}
