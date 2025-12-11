package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.Tokenizer;
import picasso.parser.tokens.Token;

/**
 * Tests that Picasso can read and tokenize expression from expression files
 * 
 * @author Anh Nhu
 * 
 */
public class UploadExpressionTests {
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
    
    @Test
    public void testLoadExpressionFromExpFile() throws Exception {

        // Expression we're testing
        String expr = "wrap(imageWrap(\"Smear.png\", x^y, y+y))";

        // Create a temporary .exp file 
        File file = File.createTempFile("testExpression", ".exp");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(expr);
        }
        
        // Read file into a String
        String fileText = java.nio.file.Files.readString(file.toPath()).trim();

        // Tokenize expressions
        List<Token> tokens = tokenizer.parseTokens(fileText);

        assertEquals(expr, fileText);
        assertTrue(tokens.size() > 0);         
        
        // Check parse using ExpressionTreeGenerator
        ExpressionTreeNode tree = parser.makeExpression(fileText);
        assertNotNull(tree); 
    
    }
    
}