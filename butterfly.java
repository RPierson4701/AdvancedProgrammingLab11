import java.awt.Component;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import java.util.Random;

/**
 * @author R.Pierson, C.Fisher, B.Antoniuk
 * @version 4/24/2-25
 */

public class butterfly extends Thread{
    final int speed = 10;
    private static final String leftButterfly = "butterflyL.gif";
    private static final String rightButterfly = "butterflyR.gif";
    private static final int DELAY_TIME = 33;
    private static Toolkit toolkit = Toolkit.getDefaultToolkit();

    private Component panel;
    private Point curLoc;
    private boolean offScreen;
    private boolean hitFlower;
    private Image butterfly;
    private boolean leftDir;

    private static final Random ran = new Random();

    public butterfly(Component panel){
        this.panel = panel;
        pickImage();
        int yStart = panel.getHeight()/2 + ran.nextInt(-panel.getHeight()/4, panel.getHeight()/4);
        if (leftDir){
            curLoc = new Point(0, yStart);
        }
        else {
            curLoc = new Point(panel.getWidth(), yStart);
        }
        System.out.println("Being created");
        offScreen = false;
    }

    /**
     * This method picks if the butterfly will come from the left or the right and uploads the photo. 
     */
    public void pickImage(){
        int pickDirection = ran.nextInt(2);
        if (pickDirection == 1){
            butterfly = toolkit.getImage(leftButterfly);
            leftDir = true;
        } 
        else {
            butterfly = toolkit.getImage(rightButterfly);
            leftDir = false;
        }
    }

    /**
     * THis method picks if the butterfly will come from the left or the right based on param. 
     * @param leftDir true if we should come from the left. 
     */
    public void pickImage(boolean leftDir){
        this.leftDir = leftDir;
        if (leftDir){
            butterfly = toolkit.getImage(leftButterfly);
        } 
        else {
            butterfly = toolkit.getImage(rightButterfly);
        }
    }


    /**
     * This method checks if we can still see our butterfly.
     * @return Returns true if we can not see the butterfly anymore.
     */
    public boolean isOffScreen(){
        return offScreen;
    }

    public boolean getLeftDir(){
        return leftDir;
    }

    /**
     * This method is helpful to obtain our point
     * @return Returns our current location so that the main method can assess whether we are getting too close to a flower and need to turn around. 
     */
    public Point getPoint(){
        return curLoc;
    }
    /**
     * This method checks if we are getting too close to a flower and need to turn around.
     * @return Returns true if we are too close to a flower, false otherwise.
     */
    public void nearFlower(boolean check){
        this.hitFlower = check;
    }

    /**
     * This method is used to redraw the butterfly.
     * @param g The graphics we are using. 
     */
    public void paint(Graphics g){
        if (!offScreen){
            g.drawImage(butterfly, curLoc.x, curLoc.y, null);
        }
    }

    /**
     * This method will use a random generator to determine the butterfly's next move.
     */
    public void nextPoint(){
        int xChange;
        if (leftDir){
            xChange = ran.nextInt(-5, 0);
        }
        else {
            xChange = ran.nextInt(0,5);
        }
        int yChange = ran.nextInt(-5,5);
        curLoc.translate(xChange, yChange);

    }

    /**
     * Helper method to change the direction.
     * @param leftDir True if the butterfly comes in from the left currently.
     * @return
     */
    public boolean changeDir(boolean leftDir){
        if (leftDir){
            return false;
        }
        return true;
    }

    @Override
    public void run(){
        while (!offScreen){
            if (hitFlower){
                leftDir = changeDir(leftDir);
                hitFlower = false;
            }
            try{
                sleep(DELAY_TIME);
            }
            catch (InterruptedException e){}
            nextPoint();
            panel.repaint();
        }

        panel.repaint();
    }


}
