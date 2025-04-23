import java.awt.*;

/**
 * @author R.Pierson, C. Fisher, B. Antoniuk
 * @version 4/23/2025
 */

public class flower extends Thread {
    final static int width = 20;
    final static int startHeight = 30;
    final static int diameter = 80;

    Color brown = Color.brown;


    private Component panel;
    private double xValue;
    private boolean isBudded;
    private boolean isBrown;
    private boolean isDead;
    private Color curFlowerColor;
    private Color curStemColor;


    public flower(Component panel, double location){
        this.xValue = location;
        this.panel = panel;
        this.curStemColor = Color.green;
        this.curFlowerColor = getRanColor();
        this.isBudded = false;
        this.isDead = false;
        this.isBrown = false;
    }

    public void paint(Graphics g){
        if (!isDead){
            if (isBudded && !isBrown){

            }
            else if (isBrown){

            }
            else {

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

    

    private Color getRanColor(){
        Random ran = new Random();
        int rVal = ran.nextInt(256);
        int gVal = ran.nextInt(256);
        int bVal = ran.nextInt(256);
        return (new Color(rVal, gVal, bVal));
    }
}