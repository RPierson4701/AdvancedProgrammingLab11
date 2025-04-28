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
    final int speed = 7;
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

    // public butterfly(Component panel){
    //     this.panel = panel;
    //     int yStart = panel.getHeight()/2 + ran.nextInt(-panel.getHeight()/4, panel.getHeight()/4);
    //     pickImage();
    //     if (leftDir){
    //         curLoc = new Point(0, yStart);
    //     }
    //     else {
    //         curLoc = new Point(panel.getWidth(), yStart);
    //     }
        
    //     offScreen = false;
    // }


    public butterfly(Component panel){
        this.panel = panel;
        int yStart = panel.getHeight()/2 + ran.nextInt(-panel.getHeight()/4, panel.getHeight()/4);
        pickImage();  // This sets leftDir randomly
        
        // Set starting position based on direction
        if (leftDir){
            curLoc = new Point(-50, yStart);  // Start slightly off-screen to the left
            butterfly = toolkit.getImage(leftButterfly);
        }
        else {
            curLoc = new Point(panel.getWidth() + 50, yStart);  // Start slightly off-screen to the right
            butterfly = toolkit.getImage(rightButterfly);
        }
        offScreen = false;
    }
    
    public void pickImage(){
        leftDir = ran.nextInt(2) == 0;  // Simplified random direction selection
        if (leftDir){
            butterfly = toolkit.getImage(leftButterfly);
        } 
        else {
            butterfly = toolkit.getImage(rightButterfly);
        }
    }














    /**
     * This method picks if the butterfly will come from the left or the right and uploads the photo. 
     */
    // public void pickImage(){
    //     int pickDirection = ran.nextInt(2);
    //     if (pickDirection == 0){
    //         butterfly = toolkit.getImage(leftButterfly);
    //         leftDir = true;
    //     } 
    //     else {
    //         butterfly = toolkit.getImage(rightButterfly);
    //         leftDir = false;
    //     }
    // }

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
            //move right if facing left
            xChange = ran.nextInt(0, 5);
        }
        else {
            //move left since facing right
            xChange = ran.nextInt(-5, 0);
        }
        //moves it up and down
        int yChange = ran.nextInt(-5,5);
        curLoc.translate(xChange, yChange);
    
        //if it flies off screen make it disappear
        if (curLoc.x < -100 || curLoc.x > panel.getWidth() + 100 || 
            curLoc.y < -100 || curLoc.y > panel.getHeight() + 100) {
            offScreen = true;
        }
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
