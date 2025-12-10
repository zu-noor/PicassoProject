package picasso.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JTextField;

import picasso.model.Pixmap;
import picasso.util.ThreadedCommand;
import picasso.util.Command;
import picasso.view.commands.*;
import picasso.parser.language.RandomExprGenerator;

/**
 * Main container for the Picasso application
 *
 * @author Robert Duvall (rcd@cs.duke.edu)
 * @author Zuhaira Noor (modifications)
 * 
 */
@SuppressWarnings("serial")
public class Frame extends JFrame {
	public Frame(Dimension size) {
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		// create GUI components
		Canvas canvas = new Canvas(this);
		canvas.setSize(size);
		this.setTitle("Code Catalysts");

		// top panel
		ButtonPanel commands = new ButtonPanel(canvas);
		
		// text field
		JTextField exprField = new JTextField(20);
		commands.add(exprField);
		
		// set up evaluation functionality
		Evaluator eval = new Evaluator();
		ThreadedCommand<Pixmap> threadedEval = new ThreadedCommand<Pixmap>(canvas, eval);
		
		Command<Pixmap> evalCommand = new Command<Pixmap>() {
			@Override
			public void execute(Pixmap target) {
				String expr = exprField.getText().trim();
				if (expr.isEmpty()) {
					return;
				}
				eval.setExpression(expr);
				threadedEval.execute(target);
			}
		};
		
		exprField.addActionListener(e -> {
			evalCommand.execute(canvas.getPixmap());
		});
		
		// random-expression generator
		RandomExprGenerator randGen = new RandomExprGenerator(8);

		// add Random command to generate and evaluate a random expression
		RandomExpression randCommand = new RandomExpression(eval, exprField, randGen);

		// buttons
		commands.add("Random", randCommand);
		commands.add("Evaluate", evalCommand);
		Reader reader = new Reader(eval);
		Animate animate = new Animate(eval, canvas);
		commands.add("Animate", animate);
		commands.add("Open", reader);
		commands.add("Save", new Writer());

		// add our container to Frame and show it
		getContentPane().add(canvas, BorderLayout.CENTER);
		getContentPane().add(commands, BorderLayout.NORTH);
		pack();
	}
}
