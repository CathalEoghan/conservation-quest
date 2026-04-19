package boardgame;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/**
 * This class represents the BoardWindow object
 */
public class BoardWindow extends JFrame {

	private static final long serialVersionUID = 1L;

	/**
	 * Opens the board art in a new window
	 */
	public BoardWindow() {
		setTitle("Board");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setAlwaysOnTop(true);

		BufferedImage boardImage = null;

		try {
			boardImage = ImageIO.read(BoardWindow.class.getResource("/images/board.png"));
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}

		int imgW = boardImage.getWidth();
		int imgH = boardImage.getHeight();

		int baseWidth = 600;
		int baseHeight = (int) ((double) imgH / imgW * baseWidth);

		ImageAccessibility panel = new ImageAccessibility(boardImage);
		add(panel);

		getContentPane().setPreferredSize(new Dimension(baseWidth, baseHeight));
		pack();

		setLocation(0, 0);

		setVisible(true);
	}
}