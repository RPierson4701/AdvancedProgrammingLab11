import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;



/**
 * Starter Code for Lab 11
 * 
 * @author Ira Goldstein
 * @version Spring 2025
 */


public class Garden extends MouseAdapter implements Runnable {

    private JPanel panel;
	private ArrayList<flower> list = new ArrayList<>();

    @Override
    public void run() {

		JFrame.setDefaultLookAndFeelDecorated(true);
		JFrame frame = new JFrame("Garden");
		frame.setPreferredSize(new Dimension(800, 800));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// JPanel with a paintComponent method
		panel = new JPanel() {
			@Override
			public void paintComponent(Graphics g) {

				// first, we should call the paintComponent method we are
				// overriding in JPanel
				super.paintComponent(g);
				int i = 0;
				while (i < list.size()){
					flower f = list.get(i);
					if (f.isDead()){
						list.remove(i);
					}
					else {
						f.paint(g);
						i++;
					}
				}

			}
		};
		frame.add(panel);
		panel.addMouseListener(this);
		// display the window we've created
		frame.pack();
		frame.setVisible(true);

    }

	@Override
	public void mousePressed(MouseEvent e){
		flower newFlower = new flower(panel, e.getPoint().x);
		list.add(newFlower);
		newFlower.setPressed(true);
		newFlower.start();
	}

	@Override
	public void mouseReleased(MouseEvent e){
		flower lastFlower = list.get(list.size() - 1);
    	lastFlower.setPressed(false);
	}

    public static void main(String args[]) {

        javax.swing.SwingUtilities.invokeLater(new Garden());
    }
}
