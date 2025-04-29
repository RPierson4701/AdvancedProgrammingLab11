import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;



/**
 * Starter Code for Lab 11
 * 
 * @author Ira Goldstein
 * @author R.Pierson, C.Fisher, B.Antoniuk
 * @version Spring 2025
 */
public class Garden extends MouseAdapter implements Runnable {

	//sets up variables
    private JPanel panel;
	public static ArrayList<flower> list = new ArrayList<>();
	private ArrayList<butterfly> butterflies = new ArrayList<>();
	private Random rng = new Random();


	/**
	 * run method for implements Runnable
	 */
    @Override
    public void run() {

		//creates Jframe
		JFrame.setDefaultLookAndFeelDecorated(true);
		JFrame frame = new JFrame("Garden");
		frame.setPreferredSize(new Dimension(800, 800));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		// JPanel with a paintComponent method
		panel = new JPanel() {

			/**
			 * paint component method used to paint your picture
			 * 
			 * @param g graphics object to do the painting
			 */
			@Override
			public void paintComponent(Graphics g) {

				// first, we should call the paintComponent method we are
				// overriding in JPanel
				super.paintComponent(g);
				int i = 0;

				//check if flowers need to be removed
				while (i < list.size()){
					flower f = list.get(i);
					if (f.isDead()){
						list.remove(i);
						continue;
					}
					else {
					//paint the flower
					f.paint(g);
				}
				i++;

			}

			//loop to remove butterflies that have flown off the screen
			for(butterfly b : butterflies)
			{
				if(!b.isOffScreen())
				{
					b.paint(g);
				}
			}
		
			}
		};
		frame.add(panel);
		panel.addMouseListener(this);
		// display the window we've created
		frame.pack();
		frame.setVisible(true);
		randomButterflies();
    }

	/**
	 * method to randomly create a butterfly every 3-6 seconds as long as a flower is present
	 * 
	 */
	public void randomButterflies() {
        // Create a new thread to periodically spawn butterflies
        Thread randomSpawner = new Thread(new Runnable() {

			/**
			 * Run for the butterfly randomizer thread
			 * 
			 */
            @Override
            public void run() {
                while (true) {
                    try {
                        // Sleep for a random time between 3 and 6 seconds
                        int randomSleepTime = 3000 + rng.nextInt(3000);
						
                        Thread.sleep(randomSleepTime);

                        // Add butterflies after the sleep
						if(!list.isEmpty())
						{
							addButterflies();
						}
                        
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
		// Start the thread
        randomSpawner.start();
    }



	/**
	 * method to add and start a new butterfly
	 */
	public void addButterflies(){
			
				//spawns a butterfly
				butterfly newb = new butterfly(panel);
				butterflies.add(newb);
				newb.start();
	}


	/**
	 * Method from MouseAdapter to track if a press has been made
	 * 
	 * @param e the mouse event for this method the mouse being pressed
	 */
	@Override
	public void mousePressed(MouseEvent e){
		//if mouse is pressed add and start a new flower at the x coordinate of the press
		flower newFlower = new flower(panel, e.getPoint().x);
		list.add(newFlower);
		newFlower.setPressed(true);
		newFlower.start();
	}


	/**
	 * Method from MouseAdapter to track if the mouse has been released
	 * 
	 * @param e the mouse event for this method the mouse being released
	 */
	@Override
	public void mouseReleased(MouseEvent e){
		//for the last flower or most recently being made
		//when mouse is released stop growwing
		flower lastFlower = list.get(list.size() - 1);
    	lastFlower.setPressed(false);
	}


	/**
 	* Main method to run program
	*
 	* @param args command line arguments not used for this program
 	*/
    public static void main(String args[]) {

        javax.swing.SwingUtilities.invokeLater(new Garden());
    }
}
