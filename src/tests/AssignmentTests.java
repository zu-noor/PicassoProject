package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.ParseException;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.operations.*;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.AssignmentToken;

/**
 * Tests simple Assignment (e.g., a = x binaryoperator y)
 * 
 * @author Zuhaira Noor
 */
public class AssignmentTests {

    private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }

    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
    }

    /**
     * Ensure that the tokenizer recognizes "a = x" as "IdentifierToken("a"), AssignmentToken, IdentifierToken("x")"
     */
    @Test
    public void testTokenizeSimpleAssignment() {
        String expression = "a = x";
        List<Token> tokens = tokenizer.parseTokens(expression);

        assertEquals(3, tokens.size());

        // first token: identifier "a"
        assertTrue(tokens.get(0) instanceof IdentifierToken);
        assertEquals("a", ((IdentifierToken) tokens.get(0)).getName());

        // second token: assignment operator "="
        assertTrue(tokens.get(1) instanceof AssignmentToken);

        // third token: identifier "x"
        assertTrue(tokens.get(2) instanceof IdentifierToken);
        assertEquals("x", ((IdentifierToken) tokens.get(2)).getName());
    }

    /**
     * After evaluating "a = x", the expression tree for "a" should be
     * the same as the expression tree for "x".
     */
    @Test
    public void testSimpleAssignmentToX() {
        ExpressionTreeNode expected = new X();

        ExpressionTreeNode assignTree = parser.makeExpression("a = x");
        ExpressionTreeNode aTree = parser.makeExpression("a");

        assertEquals(expected, assignTree);
        assertEquals(expected, aTree);
    }

    /**
     * Test assignment with addition: a = x + y
     */
    @Test
    public void testAssignmentWithAddition() {
        ExpressionTreeNode expected = new Addition(new X(), new Y());

        ExpressionTreeNode assignTree = parser.makeExpression("a = x + y");
        ExpressionTreeNode aTree = parser.makeExpression("a");

        assertEquals(expected, assignTree);
        assertEquals(expected, aTree);
    }

    /**
     * Test assignment with subtraction: a = x - y
     */
    @Test
    public void testAssignmentWithSubtraction() {
        ExpressionTreeNode expected = new Subtraction(new X(), new Y());

        ExpressionTreeNode assignTree = parser.makeExpression("b = x - y");
        ExpressionTreeNode bTree = parser.makeExpression("b");

        assertEquals(expected, assignTree);
        assertEquals(expected, bTree);
    }

    /**
     * Test assignment with multiplication: a = x * y
     */
    @Test
    public void testAssignmentWithMultiplication() {
        ExpressionTreeNode expected = new Multiplication(new X(), new Y());

        ExpressionTreeNode assignTree = parser.makeExpression("c = x * y");
        ExpressionTreeNode cTree = parser.makeExpression("c");

        assertEquals(expected, assignTree);
        assertEquals(expected, cTree);
    }

    /**
     * Test assignment with division: a = x / y
     */
    @Test
    public void testAssignmentWithDivision() {
        ExpressionTreeNode expected = new Division(new X(), new Y());

        ExpressionTreeNode assignTree = parser.makeExpression("d = x / y");
        ExpressionTreeNode dTree = parser.makeExpression("d");

        assertEquals(expected, assignTree);
        assertEquals(expected, dTree);
    }

    /**
     * Test assignment using modulation: a = x % y
     */
    @Test
    public void testAssignmentWithModulation() {
        ExpressionTreeNode expected = new Modulation(new X(), new Y());

        ExpressionTreeNode assignTree = parser.makeExpression("e = x % y");
        ExpressionTreeNode eTree = parser.makeExpression("e");

        assertEquals(expected, assignTree);
        assertEquals(expected, eTree);
    }

    /**
     * Test assignment using exponentiation: a = x ^ y
     */
    @Test
    public void testAssignmentWithExponentiation() {
        ExpressionTreeNode expected = new Exponentiation(new X(), new Y());

        ExpressionTreeNode assignTree = parser.makeExpression("f = x ^ y");
        ExpressionTreeNode fTree = parser.makeExpression("f");

        assertEquals(expected, assignTree);
        assertEquals(expected, fTree);
    }

    /**
     * Test that a variable can be used in other following assignments.
     * Like: a = x + y, b = a * x, so b should be (x + y) * x.
     */
    @Test
    public void testAssignmentWithPreviouslyDefinedVariable() {
        // First assignment (no need to make tree for this test, just have to set "a")
        parser.makeExpression("a = x + y");

        // Second assignment
        ExpressionTreeNode bTree = parser.makeExpression("b = a * x");
        ExpressionTreeNode bVarTree = parser.makeExpression("b");

        ExpressionTreeNode expected =
                new Multiplication(new Addition(new X(), new Y()), new X());

        assertEquals(expected, bTree, "b = a * x should expand to (x + y) * x");
        assertEquals(expected, bVarTree, "Using 'b' should match the stored expression");
    }

    /**
     * Test that reassigning a variable overwrites its old value.
     */
    @Test
    public void testReassignmentOverridesOldValue() {
        parser.makeExpression("a = x");
        ExpressionTreeNode first = parser.makeExpression("a");
        assertEquals(new X(), first, "After 'a = x', 'a' should be 'x'");

        parser.makeExpression("a = y");
        ExpressionTreeNode second = parser.makeExpression("a");
        assertEquals(new Y(), second, "After 'a = y', 'a' should be 'y'");
    }

    /**
     * If:
     *   a = x
     *   b = a + y   // (b = x + y)
     *   a = y       // reassign a
     * b should still be x + y, not y + y.
     */
    @Test
    public void testAssignmentVariableChangeExpression() {
        parser.makeExpression("a = x");
        parser.makeExpression("b = a + y");
        parser.makeExpression("a = y");

        ExpressionTreeNode bTree = parser.makeExpression("b");

        ExpressionTreeNode expected = new Addition(new X(), new Y());
        assertEquals(expected, bTree);
    }

    /**
     * Using an identifier that has never been defined (and is not x or y) should result in a ParseException from IdentifierAnalyzer.
     */
    @Test
    public void testUnassignedIdentifierThrowsParseException() {
        assertThrows(ParseException.class,
                () -> parser.makeExpression("unknownVar + x"),
                "Using an unassigned identifier should throw ParseException");
    }

    /**
     * "a = x +"
     * Invalid or incomplete expression on RHS.
     */
    @Test
    public void testInvalidRightHandSideExpression() {
        ParseException ex = assertThrows(ParseException.class, () -> parser.makeExpression("a = x +"));
        assertTrue(ex.getMessage().contains("Invalid or incomplete expression on the right-hand side of assignment."));
    }

    /**
     * "= x"
     * Assignment missing a variable on the LHS.
     */
    @Test
    public void testMissingLeftHandSideVariable() {
        ParseException ex = assertThrows(ParseException.class, () -> parser.makeExpression("= x"));
        assertTrue(ex.getMessage().contains("Assignment is missing a variable on the left-hand side."));
    }

    /**
     * "1 = x"
     * LHS is not an IdentifierToken.
     */
    @Test
    public void testLeftHandSideMustBeIdentifier() {
        ParseException ex = assertThrows(ParseException.class, () -> parser.makeExpression("1 = x"));
        assertTrue(ex.getMessage().contains("Left-hand side of assignment must be a variable name."));
    }

    /**
     * Prevent reassignment of x.
     */
    @Test
    public void testCannotAssignToX() {
        ParseException ex = assertThrows(ParseException.class, () -> parser.makeExpression("x = y"));
        assertTrue(ex.getMessage().contains("Cannot assign a new value to x"));
    }

    /**
     * Prevent reassignment of y.
     */
    @Test
    public void testCannotAssignToY() {
        ParseException ex = assertThrows(ParseException.class, () -> parser.makeExpression("y = x"));
        assertTrue(ex.getMessage().contains("Cannot assign a new value to y"));
    }
}
