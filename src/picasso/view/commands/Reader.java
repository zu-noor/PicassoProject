package picasso.view.commands;

import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import picasso.model.Pixmap;
import picasso.util.FileCommand;

/**
 * Open the chosen image file or expression file and display it in the Pixmap target.
 * Supports image files (JPG, PNG, etc.) and expression files (.exp).
 * 
 * @author Anh Nhu
 */
public class Reader extends FileCommand<Pixmap> {

    private final Evaluator evaluator;

    public Reader(Evaluator evaluator) {
        super(JFileChooser.OPEN_DIALOG);
        this.evaluator = evaluator;
    }

    @Override
    public void execute(Pixmap target) {
        String fileName = getFileName();
        if (fileName == null) {
        	return;
        }
        // If ends with .exp
        if (fileName.endsWith(".exp")) {
            String expressionText = readExpressionFromFile(fileName);
            if (expressionText != null) {
            	evaluator.setExpression(expressionText);
                evaluator.execute(target); // generate image in Pixmap 
                // System.out.println(expressionText);
            }
            else {
            	System.err.println("Expression file is unreadable");
            }
        }
        else {
        	// Regular image file
            target.read(fileName);
        }
     }
    
    /**
     * Reads the content of an expression file as a single string.
     */
    private String readExpressionFromFile(String fileName) {
    	String lastExpression = null;
    
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
            	line = line.trim();
            	if (line.startsWith("//") && line.isEmpty()) {
            		continue;
            	}
            	lastExpression = line;
            }
            return lastExpression;
            
            
            
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
