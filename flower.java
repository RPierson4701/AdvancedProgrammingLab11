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

    private Component panel;
    private double xValue;
    private boolean isBudded;
    private boolean isBrown;
    private boolean isDead;
    private Color curFlowerColor;
    private Color curStemColor;
    private double curHeight;
    private double startHeight;


    public flower(Component panel, double location){
        this.xValue = location;
        this.panel = panel;
        this.curStemColor = Color.green;
        this.curFlowerColor = getRanColor();
        this.isBudded = false;
        this.isDead = false;
        this.isBrown = false;
        this.startHeight = panel.getSize().getHeight() - 30;
        this.curHeight = startHeight;
    }

    public void paint(Graphics g){
        
        if (!isDead){
            if (isBudded && !isBrown){
                g.setColor(curStemColor);
                g.drawRect((int) xValue, (int) startHeight, width, (int) curHeight);
                g.setColor(curFlowerColor);
                g.drawOval((int) xValue, (int) curHeight, diameter/2, diameter/2);
            }
            //Turning brown
            //else if (isBrown){

            //}
            //Just for the stem
            else {
                g.setColor(curStemColor);
                g.drawRect((int) xValue, (int) startHeight, width, (int) curHeight);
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

    public void run(){
        Random ran = new Random();
        int brownTime = ran.nextInt(15000, 30000);
        


    }

    private Color getRanColor(){
        Random ran = new Random();
        int rVal = ran.nextInt(256);
        int gVal = ran.nextInt(256);
        int bVal = ran.nextInt(256);
        return (new Color(rVal, gVal, bVal));
    }
}