/**
 * 
 */
package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * 
 * @author Anh Nhu
 * Represents the Caret (exponentiate ^) sign token
 */
public class CaretToken extends CharToken implements OperationInterface {
	public CaretToken() {
		super(CharConstants.CARET);
	}

}
