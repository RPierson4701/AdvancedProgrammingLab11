import java.awt.*;
import java.awt.Graphics.*;
import java.util.Random;

/**
 * @author R.Pierson, C. Fisher, B. Antoniuk
 * @version 4/23/2025
 */

public class flower extends Thread {
    final static int width = 20;
    final static int diameter = 80;
    final static int DEAD_TIME = 2000;
    final static int GROW_SPEED = 10;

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

    

    public void paint(Graphics g){

        if (!isDead){
            //Stem Growing
            g.setColor(curStemColor);
            g.fillRect((int) xValue, (int) panel.getHeight() - (int) curHeight, width, (int) curHeight);

            //Flower Growing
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

    public boolean isBudded(){
        return isBudded;
    }

    public boolean isBrown(){
        return isBrown;
    }

    public boolean isDead(){
        return isDead;
    }

    public int[] stemBoundaries(){
        int[] coords = {(int) xValue, (int) startHeight - (int) curHeight, width, (int) curHeight};
        return coords;
    }

    public int[] flowerBoundingBox() {
        // Returns the x, y, width, height of the bounding box of the flower's circle (flower head)
        int boxX = (int) (xValue - diameter / 2);
        int boxY = (int) (panel.getHeight() - curHeight - diameter / 2);
        int boxWidth = diameter;
        int boxHeight = diameter;
        return new int[]{boxX, boxY, boxWidth, boxHeight};
    }


    public int[] flowerBoundaries(){
        if (isBudded){
            int[] coords = {(int) (xValue - 11), (int) startHeight - (int) curHeight - (int) diameter / 4, diameter / 2, diameter / 2};
            return coords;
        }
        int[] noBud = {0,0,0,0};
        return noBud;
    }

    public void run(){
        Random ran = new Random();
        int brownTime = ran.nextInt(15000, 30000);

        while (pressed){
            curHeight = curHeight + GROW_SPEED;
            //System.out.println("Height to grow to: " + curHeight);
            panel.repaint();
            try {
                sleep (25);
            }
            catch (InterruptedException e){
            }
            
        }

        this.isBudded = true;
        panel.repaint();

        try {
            sleep(brownTime);
        }
        catch (InterruptedException e){}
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

            if (!isDead) {
                isDead = true;
                panel.repaint();
            }
            
        }

        panel.repaint();

    }

    public void setPressed(boolean pressed){
        this.pressed = pressed;
    }

    private Color getRanColor(){
        Random ran = new Random();
        int rVal = ran.nextInt(256);
        int gVal = ran.nextInt(256);
        int bVal = ran.nextInt(256);
        return (new Color(rVal, gVal, bVal));
    }
}