package picasso.view.commands;

import javax.swing.JFileChooser;

import picasso.model.Pixmap;
import picasso.util.FileCommand;

/**
 * Save the chosen file as a chosen file type. Defaults to .jpg if none specified
 * 
 * @author Robert C Duvall
 */
public class Writer extends FileCommand<Pixmap> {
	public Writer() {
		super(JFileChooser.SAVE_DIALOG);
	}

	public void execute(Pixmap target) {
		String fileName = getFileName();
		if (fileName != null) {
			if (fileName.contains(".")) { target.write(fileName); }
			else { target.write(fileName+".jpg"); }
		}
	}
}
