import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
public class Paddle implements KeyListener{
    int y1;
    int y2;
    int x1;
    int x2;
    final int PADDLE_HEIGHT;
    final int PADDLE_WIDTH;
    final int PANEL_HEIGHT;
    final int PANEL_WIDTH;
    final int PADDLE_SPEED = 10;
    boolean wKey = false;
    boolean sKey = false;
    boolean upKey = false;
    boolean downKey = false;
    
    
    
    Paddle(int y, int PADDLE_HEIGHT, int PADDLE_WIDTH, int PANEL_HEIGHT, int PANEL_WIDTH){
        y1 = y;
        y2 = y;
        x1 = 0;
        x2 = PANEL_WIDTH - PADDLE_WIDTH;
        this.PADDLE_HEIGHT = PADDLE_HEIGHT;
        this.PADDLE_WIDTH = PADDLE_WIDTH;
        this.PANEL_HEIGHT = PANEL_HEIGHT;
        this.PANEL_WIDTH = PANEL_WIDTH;
        

        
    }
    public void draw ( Graphics g2D ){
        g2D.setColor(new Color(11, 184, 20));
        move();
        g2D.fillRect(x1, y1, PADDLE_WIDTH, PADDLE_HEIGHT);
        g2D.fillRect(x2, y2, PADDLE_WIDTH, PADDLE_HEIGHT);

    }
    public void move(){
        if( wKey && upKey && !sKey &&! downKey){
            y1 = y1 - PADDLE_SPEED;
            y2 = y2 - PADDLE_SPEED;
        }else if ( wKey && downKey && !sKey && !upKey ){
            y1 = y1 - PADDLE_SPEED;
            y2 = y2 + PADDLE_SPEED;
        }else if ( sKey && upKey && !wKey && !downKey ){
            y1 = y1 + PADDLE_SPEED;
            y2 = y2 - PADDLE_SPEED;
        }else if ( sKey && downKey && !wKey && !upKey ){
            y1 = y1 + PADDLE_SPEED;
            y2 = y2 + PADDLE_SPEED;
        }else if ( wKey && !downKey && !sKey && !upKey ){
            y1 = y1 - PADDLE_SPEED;
        }else if ( !wKey && !downKey && sKey && !upKey ){
            y1 = y1 + PADDLE_SPEED;
        }else if ( !wKey && downKey && !sKey && !upKey ){
            y2 = y2 + PADDLE_SPEED;
        }else if ( !wKey && !downKey && !sKey && upKey ){
            y2 = y2 - PADDLE_SPEED;
        }else if ( wKey && downKey && !sKey && upKey ){
            y1 = y1 - PADDLE_SPEED;
        }else if ( !wKey && downKey && sKey && upKey ){
            y1 = y1 + PADDLE_SPEED;
        }else if ( wKey && downKey && sKey && !upKey ){
            y2 = y2 + PADDLE_SPEED;
        }else if ( wKey && !downKey && sKey && upKey ){
            y2 = y2 - PADDLE_SPEED;
        }
        
        if ( y1 < 0 ){
            y1 = 0;
        }
        if ( y2 < 0 ){

            y2 = 0;
        }
        if ( y1 + PADDLE_HEIGHT > PANEL_HEIGHT){
            y1 = PANEL_HEIGHT - PADDLE_HEIGHT;
        }
        if ( y2 + PADDLE_HEIGHT > PANEL_HEIGHT ){
            y2 = PANEL_HEIGHT - PADDLE_HEIGHT;
        }

        
    }


    @Override
    public void keyTyped(KeyEvent e) {
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
    
        if ((y1 + PADDLE_HEIGHT) < PANEL_HEIGHT ){
            if ( e.getKeyCode() == KeyEvent.VK_S ){
                sKey = true;
            }
        }
        if((y2 + PADDLE_HEIGHT) < PANEL_HEIGHT ){    
            if ( e.getKeyCode() == KeyEvent.VK_DOWN ){
                downKey = true;
            }

        }
        if (  y1 > 0 ){
            if ( e.getKeyCode() == KeyEvent.VK_W ){
                wKey = true;
            }
        }
        if( y2 > 0 ){
            if ( e.getKeyCode() == KeyEvent.VK_UP ){
                upKey = true;
            }
        }  
           

        
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if ( e.getKeyCode() == KeyEvent.VK_S ){
            sKey = false;
        }
        if ( e.getKeyCode() == KeyEvent.VK_DOWN ){
            downKey = false;
        }
        if ( e.getKeyCode() == KeyEvent.VK_W ){
            wKey = false;
        }
        if ( e.getKeyCode() == KeyEvent.VK_UP ){
            upKey = false;
        }
        

    }
    
}
