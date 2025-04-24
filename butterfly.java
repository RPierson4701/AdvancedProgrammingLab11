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

public class butterfly {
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

    private static final Random ran = new Random();

    public butterfly(Component panel){
        this.panel = panel;
        String pointStartDir = pickImage();
        int yStart = panel.getHeight()/2 + ran.nextInt(-panel.getHeight()/4, panel.getHeight()/4);
        if (pointStartDir.equals("leftButterfly")){
            curLoc = new Point(0, yStart);
        }
        else {
            curLoc = new Point(panel.getWidth(), yStart);
        }
    }

    public String pickImage(){
        int pickDirection = ran.nextInt(2);
        if (pickDirection == 1){
            butterfly = toolkit.getImage(leftButterfly)
            return leftButterfly;
        } 
        else {
            butterfly = toolkit.getImage(rightButterfly);
            return rightButterfly;
        }
    }

    public boolean isOffScreen(){
        return offScreen;
    }

    public boolean isNearFlower(){
        return hitFlower;
    }

    public void paint(Graphics g){
        
    }

    public void run(){

    }


}
