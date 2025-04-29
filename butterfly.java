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
    private boolean bounced = false;
    private int bounceDelay = 0;

    private static final Random ran = new Random();

   

    /**
     * Butterfly constructor to make a butterfly object
     * 
     * @param panel the panel to put the butterfly
     */
    public butterfly(Component panel){
        //range to create butterflies
        this.panel = panel;
        int yStart = panel.getHeight()/2 + ran.nextInt(-panel.getHeight()/4, panel.getHeight()/4);
        //randomly sets leftDir
        pickImage();  
        
        // Set starting position based on direction
        if (leftDir){
            //starts at left
            curLoc = new Point(-20, yStart);  
            butterfly = toolkit.getImage(rightButterfly);
        }
        else {
            //starts at right
            curLoc = new Point(panel.getWidth() + 20, yStart);  
            butterfly = toolkit.getImage(leftButterfly);
        }
        //it starts on screen
        offScreen = false;
    }


    public boolean hitStem(flower f){
        int[] stemBounds = f.stemBoundaries();
        int stemX = stemBounds[0];
        int stemY = stemBounds[1];
        int stemWidth = stemBounds[2];
        int stemHeight = stemBounds[3];

        int butterflyWidth = butterfly.getWidth(null);
        int butterflyHeight = butterfly.getHeight(null);

        // Check if the butterfly's current location intersects with the stem's rectangle
        return curLoc.x < stemX + stemWidth && curLoc.x + butterflyWidth > stemX && curLoc.y < stemY + stemHeight && curLoc.y + butterflyHeight > stemY;
    }


    public boolean hitFlower(flower f) {
        
        int flowerCenterX = (int) f.xValue - 30;
        int flowerCenterY = (int) panel.getHeight() - (int) f.curHeight - (int) f.diameter / 2;
        int radius = f.diameter / 2;
        int offset = 20;

        
        for (int i = 0; i < 4; i++) {
            int angle = 90 * i;
            double rad = Math.toRadians(angle);
            int offsetX = (int) (Math.cos(rad) * offset);
            int offsetY = (int) (Math.sin(rad) * offset);

           
            int petalX = flowerCenterX + offsetX + 19;
            int petalY = flowerCenterY + offsetY;

            
            if (Math.pow(curLoc.x - petalX, 2) + Math.pow(curLoc.y - petalY, 2) <= Math.pow(radius, 2)) {
                return true;
            }
        }

        return false;
    }









    /**
     * This method picks if the butterfly will come from the left or the right and uploads the photo. 
     */
    public void pickImage(){
        // randomly picks a dirrection
        leftDir = ran.nextInt(2) == 0;  
        if (leftDir){
            //left version
            butterfly = toolkit.getImage(leftButterfly);
            leftDir = true;
        } 
        else {

            //right version
            butterfly = toolkit.getImage(rightButterfly);
            leftDir = false;
        }
    }

    /**
     * method to change dirrection
     */
    public void bounce()
    {
        if(!bounced){
            leftDir = !leftDir;

            if(leftDir)
            {
                butterfly = toolkit.getImage(rightButterfly);
            }
            else
            {
                butterfly = toolkit.getImage(leftButterfly);
            }
        }
    
        bounced = true;
        bounceDelay = 10;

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
            for(flower f : Garden.list)
            {
                if(hitStem(f) || hitFlower(f))
                {
                    bounce();
                    break;
                }
            }

            if(bounced)
            {
                bounceDelay--;
                if(bounceDelay <= 0)
                {
                    bounced = false;
                }
            }
            //if (hitFlower){
            //    leftDir = changeDir(leftDir);
            //    hitFlower = false;
            //}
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
