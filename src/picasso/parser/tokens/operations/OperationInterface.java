package picasso.parser.tokens.operations;


/**
 * Interface for all operators, specifying the order they are executed in arithmetic.
 * 
 * @author Emma Strickland
 */
public interface OperationInterface {
	
	static final int CONSTANT = 0;
	static final int GROUPING = 1; // parentheses
	static final int ADD_OR_SUBTRACT = 2;
	static final int MULTIPLY_OR_DIVIDE = 3;
	static final int EXPONENT = 4;
	static final int NEGATE = 5;
	
	/**
	 * Retrieves the order of operations (one of the above variables)
	 * specified in each OperatorToken child class
	 * 
	 * @return integer representing order of operations
	 */
	public int getOrderOfOperation();

}
