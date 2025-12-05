package picasso.view.commands;

import javax.swing.JOptionPane;

import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.parser.ParseException;
import picasso.parser.ExpressionTreeGenerator;

/**
 * Command that prompts the user for an expression and uses the Evaluator
 * to evaluate it on the canvas.
 * 
 * @author Zuhaira Noor
 */
public class Input implements Command<Pixmap> {

    private final Evaluator evaluator;

    /**
     * Constructs an Input command that will configure the Evaluator.
     *
     * @param evaluator the Evaluator that uses the user's expression
     */
    public Input(Evaluator evaluator) {
        this.evaluator = evaluator;
    }

    @Override
    public void execute(Pixmap target) {

        javax.swing.JTextField field = new javax.swing.JTextField(20);

        // Create pane so we can control buttons & behavior
        JOptionPane pane = new JOptionPane(
                new Object[] { "Enter an expression to evaluate:", field },
                JOptionPane.PLAIN_MESSAGE,
                JOptionPane.OK_CANCEL_OPTION,
                null,null,null);

        javax.swing.JDialog dialog = pane.createDialog(null, "Input Expression");

        // ENTER key evaluates immediately
        field.addActionListener(e -> {
            String expr = field.getText().trim();
            if (expr.isEmpty()) {
                dialog.dispose();
                return;
            }
            try {
                evaluator.setExpression(expr);
                evaluator.execute(target);      // throws ParseException if invalid
                dialog.dispose();
            } catch (ParseException pe) {
                // invalid expression
            	pe.printStackTrace();
                JOptionPane.showMessageDialog(dialog,"Invalid expression!","Parse Error",JOptionPane.ERROR_MESSAGE);
                // dialog stays open so user can fix expression
            } catch (RuntimeException ex) {
            	ex.printStackTrace();
                // any other unexpected runtime errors
                JOptionPane.showMessageDialog(dialog,"Error while evaluating expression.","Evaluation Error",JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);

        // If user clicks OK button, it sets expression in Evaluator
        Object result = pane.getValue();
        if (result != null && result.equals(JOptionPane.OK_OPTION)) {
            String expr = field.getText().trim();
            if (!expr.isEmpty()) {
            	try {
                    // try parsing the expression
                    ExpressionTreeGenerator gen = new ExpressionTreeGenerator();
                    gen.makeExpression(expr);  // throws ParseException if invalid

                    // set valid expression in Evaluator
                    evaluator.setExpression(expr);

                } catch (ParseException pe) {
                	pe.printStackTrace();
                    JOptionPane.showMessageDialog(dialog,"Invalid expression!","Parse Error",JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        // do nothing if canceled or dialog box closed
    }

}
