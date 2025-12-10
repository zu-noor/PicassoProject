package picasso.view.commands;
import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.view.Canvas;

public class Animate implements Command<Pixmap> {
	 private Evaluator evaluator;
	 private Canvas canvas;
	 
	 public Animate(Evaluator evaluator, Canvas canvas) {
		 this.evaluator = evaluator;
		 this.canvas = canvas;
	 }

	 @Override
	 public void execute(Pixmap target) {
		 new Thread(() -> {
			 try {
				 // loop forward, from 0 to 1
				 for (double t = 0; t <= 4; t += 0.04) { // 0.02 is the step size, increases t by 2% each frame 
					 evaluator.setTime(t);
					 evaluator.execute(target);
					 canvas.repaint();
					 Thread.sleep(30); // pause for 30 ms
				 }
				 // loop backward from 1 to 0
				 for (double t = 4; t >=0 ; t -= 0.04) {
					 evaluator.setTime(t);
					 evaluator.execute(target);
					 canvas.repaint();
					 Thread.sleep(30);
				 }
			 }
			  catch (InterruptedException e) {
				  System.out.println("Animation interrupted!");
			  }
	 }).start();
	 }
}
