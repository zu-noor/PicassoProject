package picasso.parser.tokens.operations;

import picasso.parser.tokens.chars.CharToken;

/**
 * A parent class that represents operator tokens with a specified order of operation.
 * 
 * @author Emma Strickland
 */

public class OperatorToken extends CharToken implements OperationInterface {
	private int order;
	
	public OperatorToken(int ch, int order) {
		super(ch);
		this.order = order;
		
	}
	
	public int getOrderOfOperation() {
		return order;
	}

	/**
	 * @see picasso.parser.tokens.Token#isConstant()
	 */
	@Override
	public boolean isConstant() {
		return false;
	}

	/**
	 * @see picasso.parser.tokens.Token#isOperator()
	 */
	@Override
	public boolean isOperator() {
		return true;
	}
	
	/**
	 * @see picasso.parser.tokens.Token#isFunction()
	 */
	@Override
	public boolean isFunction() {
		return false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}
		return obj.getClass().equals(this.getClass());
	}

}
