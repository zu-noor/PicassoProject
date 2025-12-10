package picasso.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JTextField;

import picasso.model.Pixmap;
import picasso.util.ThreadedCommand;
import picasso.util.Command;
import picasso.view.commands.*;

/**
 * Main container for the Picasso application
 * Includes History Extension
 *
 * @author Ayman Chowdhury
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

		// add commands to test here
		ButtonPanel commands = new ButtonPanel(canvas);

		JTextField exprField = new JTextField(20);
        commands.add(exprField);

		HistoryPanel historyPanel = new HistoryPanel(exprField);

		Evaluator eval = new Evaluator();
        ThreadedCommand<Pixmap> threadedEval = new ThreadedCommand<Pixmap>(canvas, eval);

		Command<Pixmap> evalCommand = new Command<Pixmap>() {
            @Override
            public void execute(Pixmap target) {
                String expr = exprField.getText().trim();
                if (expr.isEmpty()) return;
                
                eval.setExpression(expr);
                threadedEval.execute(target);
                
                historyPanel.addExpression(expr);
            }
        };

		exprField.addActionListener(e -> {
            evalCommand.execute(canvas.getPixmap());
        });

		commands.add("Evaluate", evalCommand);
        commands.add("Open", new Reader());
        commands.add("Save", new Writer());

		// add our container to Frame and show it
		getContentPane().add(canvas, BorderLayout.CENTER);
        getContentPane().add(commands, BorderLayout.NORTH);
        getContentPane().add(historyPanel, BorderLayout.EAST);
        
        pack();
	}
}
