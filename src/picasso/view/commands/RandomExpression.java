package picasso.view.commands;

import javax.swing.JTextField;

import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.parser.language.RandomExprGenerator;

/**
 * Command that generates a random Picasso expression, shows it
 * in the expression text field, and evaluates it in the canvas.
 *
 * @author Zuhaira Noor
 */
public class RandomExpression implements Command<Pixmap> {

    private final Evaluator evaluator;
    private final JTextField exprField;
    private final RandomExprGenerator generator;

    /**
     * @param evaluator  existing Evaluator used to evaluate expressions
     * @param exprField  text field that displays the current expression
     * @param generator  random expression generator
     */
    public RandomExpression(Evaluator evaluator, JTextField exprField, RandomExprGenerator generator) {
        this.evaluator = evaluator;
        this.exprField = exprField;
        this.generator = generator;
    }

    @Override
    public void execute(Pixmap target) {
        // prompt generator for a new random expression string
        String expr = generator.buildExpression();

        // Set text field with the randomly generated expression so user can see it
        exprField.setText(expr);

        // Evaluate randomly generated expression using existing Evaluator
        evaluator.setExpression(expr);
        evaluator.execute(target);
    }
}
