package picasso.view.commands;

import javax.swing.JOptionPane;

import picasso.model.Pixmap;
import picasso.util.Command;

/**
 * Command that prompts the user for an expression and uses the Evaluator
 * to evaluate it on the canvas.
 */
public class Input implements Command<Pixmap> {

    private final Evaluator evaluator;

    /**
     * Construct an Input command that will configure the given Evaluator.
     *
     * @param evaluator the Evaluator that should use the user's expression
     */
    public Input(Evaluator evaluator) {
        this.evaluator = evaluator;
    }

    @Override
    public void execute(Pixmap target) {
        String expr = JOptionPane.showInputDialog(
                null,
                "Enter an expression to evaluate:",
                "Input Expression",
                JOptionPane.PLAIN_MESSAGE);

        if (expr != null && !expr.trim().isEmpty()) {
            // set the expression in the Evaluator
            evaluator.setExpression(expr.trim());

            // evaluate using this new expression
            evaluator.execute(target);
        }
        // if expr is null or blank, do nothing
    }
}
