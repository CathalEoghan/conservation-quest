package boardgame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.JPanel;

/**
 * This class represents the ImageAccessibility object
 */
public class ImageAccessibility extends JPanel {

	private static final long serialVersionUID = 1L;

	private final Image image;
	private double zoom = 1.0;
	private int offsetX = 0;
	private int offsetY = 0;
	private int lastX, lastY;

	public ImageAccessibility(Image image) {
		this.image = image;

		setBackground(new Color(15, 25, 35));
		setDoubleBuffered(true);

		// zoom using mouse or mousepad
		addMouseWheelListener(e -> {
			double delta = -0.1 * e.getPreciseWheelRotation();
			zoom += delta;
			if (zoom < 0.2)
				zoom = 0.2;
			if (zoom > 5.0)
				zoom = 5.0;
			repaint();
		});

		// Drag to pan
		addMouseListener(new java.awt.event.MouseAdapter() {
			public void mousePressed(java.awt.event.MouseEvent e) {
				lastX = e.getX();
				lastY = e.getY();
			}
		});

		addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
			public void mouseDragged(java.awt.event.MouseEvent e) {
				offsetX += e.getX() - lastX;
				offsetY += e.getY() - lastY;
				lastX = e.getX();
				lastY = e.getY();
				repaint();
			}
		});
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;

		int panelW = getWidth();
		int panelH = getHeight();

		int imgW = image.getWidth(null);
		int imgH = image.getHeight(null);

		// (maintain aspect ratio)
		double scaleX = (double) panelW / imgW;
		double scaleY = (double) panelH / imgH;
		double baseScale = Math.min(scaleX, scaleY);

		// Final scale = base scale × user zoom
		double finalScale = baseScale * zoom;

		int drawW = (int) (imgW * finalScale);
		int drawH = (int) (imgH * finalScale);

		int x = (panelW - drawW) / 2 + offsetX;
		int y = (panelH - drawH) / 2 + offsetY;

		g2.drawImage(image, x, y, drawW, drawH, this);
	}
}