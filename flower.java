import java.awt.*;
import java.util.Random;

/**
 * @author R.Pierson, C. Fisher, B. Antoniuk
 * @version 4/23/2025
 */
public class flower extends Thread {

    //class variables
    final static int width = 20;
    final static int diameter = 80;
    final static int DEAD_TIME = 2000;
    final static int GROW_SPEED = 10;

    //instance variables
    private Component panel;
    public double xValue;
    private boolean isBudded;
    private boolean isBrown;
    private boolean isDead;
    private Color curFlowerColor;
    private Color curStemColor;
    public double curHeight;
    private double startHeight;
    private boolean turnedBrown;
    private boolean pressed;
    
    

    /**
     * Constructor to create the flower object and initialize its variables
     * 
     * @param panel the Jpanel to place the flower on
     * @param location the spot to make the flower
     */
    public flower(Component panel, double location){
        this.xValue = location;
        this.panel = panel;
        this.curStemColor = Color.green;
        this.curFlowerColor = getRanColor();
        this.isBudded = false;
        this.isDead = false;
        this.isBrown = false;
        this.startHeight = panel.getHeight();
        this.curHeight =  30;
        this.turnedBrown = false;
    }

    

    /**
     * paint method for painting proper objects in proper positions
     * 
     * @param g graphics object to draw
     */
    public void paint(Graphics g){

        if (!isDead){
            //If not dead paint the step
            g.setColor(curStemColor);
            g.fillRect((int) xValue, (int) panel.getHeight() - (int) curHeight, width, (int) curHeight);

            //If the flower is budded or done growing draw the flower 
            if (isBudded){
                g.setColor(curFlowerColor);

            // The position for the center of the flower
            int centerX = (int) xValue - 30;
            int centerY = (int) panel.getHeight() - (int) curHeight - (int) diameter / 2;

            // Adjust the overlap for the circles
            int offset = 20;

            // Draw 4 overlapping circles at 90-degree intervals
            for (int i = 0; i < 4; i++) {
                int angle = 90 * i;
                double rad = Math.toRadians(angle);
                int offsetX = (int) (Math.cos(rad) * offset);
                int offsetY = (int) (Math.sin(rad) * offset);

                // Draw each circle with its own offset
                g.fillOval(centerX + offsetX + 19, centerY + offsetY, diameter / 2, diameter / 2);
                }
            }
        }
        
        
    }


    /**
     * Method to return if the flower is budded
     * 
     * @return boolean if it is budded
     */
    public boolean isBudded(){
        return isBudded;
    }


    /**
     * Method to return if the flower is brown
     * 
     * @return boolean if it is brown
     */
    public boolean isBrown(){
        return isBrown;
    }


    /**
     * Method to return if the flower is dead
     * 
     * @return boolean if it is dead
     */
    public boolean isDead(){
        return isDead;
    }


    /**
     * Stores boudaries for the stem
     * 
     * @return int[] the array containing the stem boundaries
     */
    public int[] stemBoundaries()
    {
        //stores the boundaries of the stem in an int array
        int[] coords = {(int) xValue, (int) startHeight - (int) curHeight, width, (int) curHeight};
        return coords;
    }



    /**
     * Stores boudaries for the flower head
     * 
     * @return int[] the array containing the flower head boundaries
     */
    public int[] flowerBoundaries(){
        //make sure you have a flower head
        if (isBudded){
            //store the boundarues and return
            int[] coords = {(int) (xValue - 11), (int) startHeight - (int) curHeight - (int) diameter / 4, diameter / 2, diameter / 2};
            return coords;
        }

        //otherwise there are no boundaries
        int[] noBud = {0,0,0,0};
        return noBud;
    }


    /**
     * Run method for the flower threads
     * 
     */
    public void run(){
        //set a random time between 15 and 30 seconds 
        Random ran = new Random();
        int brownTime = ran.nextInt(15000, 30000);

        //while pressed so we know we want to keep growing
        while (pressed){
            //keep growing
            curHeight = curHeight + GROW_SPEED;
            panel.repaint();
            try {
                sleep (25);
            }
            catch (InterruptedException e){
            }
            
        }

        //after we are done growing, bud
        this.isBudded = true;
        panel.repaint();

        try {
            sleep(brownTime);
        }
        catch (InterruptedException e){}

        //when we are brown, turn brown
        isBrown = true;
        curStemColor = (new Color(102, 51, 0));
        curFlowerColor = (new Color(102, 51, 0));
        turnedBrown = true;
        panel.repaint();

        if (turnedBrown){
            try{
                sleep(DEAD_TIME);
            }
            catch (InterruptedException e){
            }

            //not dead yet
            if (!isDead) {
                isDead = true;
                panel.repaint();
            }  
        }
        
        //dead
        panel.repaint();

    }

    /**
     * Set method for communicating with the garden to keep growing a flower
     * 
     * @param pressed if the mouse is pressed
     */
    public void setPressed(boolean pressed){
        this.pressed = pressed;
    }


    /**
     * Generates a random color
     * 
     * @return The color generated
     */
    private Color getRanColor(){
        Random ran = new Random();
        //uses random to get rgb values
        int rVal = ran.nextInt(256);
        int gVal = ran.nextInt(256);
        int bVal = ran.nextInt(256);
        //returns the color
        return (new Color(rVal, gVal, bVal));
    }
}