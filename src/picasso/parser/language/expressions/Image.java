package picasso.parser.language.expressions;

import java.awt.Color;
import java.awt.Dimension;
import java.io.File;

import picasso.model.Pixmap;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents an image file
 * 
 * @author Samuel Wizda
 *
 */
public class Image extends ExpressionTreeNode {

	private String name;
	private Pixmap myPix = new Pixmap(name);

	public Image(String name) {
		this.name = name;
	}

	@Override
	public RGBColor evaluate(double x, double y) {
		Dimension size = myPix.getSize();
		int w = (int) ((size.getWidth()+1)/2*size.getWidth());
		if (w == size.getWidth()) w--;
		int h = (int) ((size.getHeight()+1)/2*size.getHeight());
		if (h == size.getWidth()) h--;
		
		Color oneColor = myPix.getColor(w, h);
		RGBColor fullColor = new RGBColor(oneColor);
		return fullColor;
	}

	public String getName() {
		return name;
	}
	//(...+1)/2*[frameSize] and then limit before the frameSize max.
}
