package picasso.parser.language.expressions;

import java.awt.Color;
import java.awt.Dimension;
import java.io.File;


import picasso.model.Pixmap;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents an image file expression tree node
 * 
 * @author Samuel Wizda
 *
 */
public class Image extends ExpressionTreeNode {

	private String name;
	private Pixmap myPix;

	/**
	 * constructs Image node with a file name
	 * @param name
	 */
	public Image(String name) {
		this.name = name;
		this.myPix = new Pixmap("images"+File.separator+name);
		//System.out.println(this.myPix.getName());
	}

	/**
	 * 
	 * @param x
	 * @param y
	 * @return
	 * @see picasso.parser.language.ExpressionTreeNode#evaluate(double, double)
	 */
	@Override
	public RGBColor evaluate(double x, double y, double t) {
		Dimension size = myPix.getSize();
		//(...+1)/2*[frameSize] and then limit before the frameSize max.
		int w = (int) ((x+1)/2*size.getWidth());
		if (w == (int) size.getWidth()) w--;
		int h = (int) ((y+1)/2*size.getHeight());
		if (h == (int) size.getWidth()) h--;
		
		Color oneColor = myPix.getColor(w, h);
		RGBColor fullColor = new RGBColor(oneColor);
		return fullColor;
	}

	/**
	 * 
	 * @return file name
	 */
	public String getName() {
		return name;
	}
}
