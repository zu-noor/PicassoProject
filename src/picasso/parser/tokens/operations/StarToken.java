package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the star sign token
 * 
 */
public class StarToken extends CharToken implements OperationInterface {
	public StarToken() {
		super(CharConstants.STAR);
	}
	/**
     * toString for testing purposes
     * @return "*"
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return "*";
    }
}
