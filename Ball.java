import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
public class Ball {
    Paddle paddles;
    final int BALL_WIDTH = 35;
    final int BALL_HEIGHT = 35;
    final int PANEL_HEIGHT;
    final int PANEL_WIDTH;
    int xBall;
    int yBall;
    int xBallSpeed;
    int yBallSpeed;
    int speedLowerLimit = 5;
    int speedUpBound = 11;
    int firstSpeedXDecreaser = 6;
    Random random;
    Ball(Paddle paddles, int PANEL_HEIGHT, int PANEL_WIDTH){
        this.paddles = paddles;
        this.PANEL_HEIGHT = PANEL_HEIGHT;
        this.PANEL_WIDTH = PANEL_WIDTH;
        xBall = PANEL_WIDTH / 2 - BALL_WIDTH / 2;
        yBall = PANEL_HEIGHT / 2 - BALL_HEIGHT / 2;
        random = new Random();

        // initilazing first speed
        firstSpeed();


    }
    public void firstSpeed(){
        if ( random.nextBoolean() ){
            xSpeedRandom();
            xBallSpeed = xBallSpeed - firstSpeedXDecreaser;
        }else{
            xSpeedRandom();
            xBallSpeed = xBallSpeed - firstSpeedXDecreaser;
            xBallSpeed = - xBallSpeed;
        }
        if ( random.nextBoolean() ){
            upSpeedRandom();
        }else{
            downSpeedRandom();
        }
    
    }
    public void xSpeedRandom(){
        xBallSpeed = random.nextInt(speedLowerLimit) + speedUpBound; 
    }
    public void upSpeedRandom(){
        yBallSpeed = -(random.nextInt(speedLowerLimit) + speedUpBound);
    }
    public void downSpeedRandom(){
        yBallSpeed = random.nextInt(speedLowerLimit) + speedUpBound;
    }

    public void draw(Graphics2D g2d){
        g2d.setColor(Color.white);
        g2d.fillOval(xBall, yBall, BALL_WIDTH, BALL_HEIGHT);
        move();
    }
    public void move(){

        // Upper and lower collusion
        if ( yBall <= 0 ){
            downSpeedRandom();
        }
        if ( yBall + BALL_HEIGHT >= PANEL_HEIGHT ){
            upSpeedRandom();
        }

        // Left side collusion
        
        if ( xBall <= paddles.PADDLE_WIDTH && xBall > 0 ){
            if ( yBall <= paddles.y1 + paddles.PADDLE_HEIGHT && yBall + BALL_HEIGHT >= paddles.y1 ){
                xSpeedRandom();
                if ( yBallSpeed > 0 ){
                    downSpeedRandom();
                }else{
                    upSpeedRandom();
                }
            }
        }
        // Right side collusion

        if ( xBall + BALL_WIDTH >= PANEL_WIDTH - paddles.PADDLE_WIDTH && xBall < PANEL_WIDTH ){
            if ( yBall <= paddles.y2 + paddles.PADDLE_HEIGHT && yBall + BALL_HEIGHT >= paddles.y2 ){
                xSpeedRandom();
                xBallSpeed = - xBallSpeed;
                if ( yBallSpeed > 0 ){
                    downSpeedRandom();
                }else{
                    upSpeedRandom();
                }
            }
        }

        if ( xBall <= 0 ){
            Score.score2++;
            xBall = PANEL_WIDTH / 2 - BALL_WIDTH / 2;
            yBall = PANEL_HEIGHT / 2 - BALL_HEIGHT / 2;
            firstSpeed();
            paddles.y1 = (PANEL_HEIGHT / 2 - paddles.PADDLE_HEIGHT / 2);
            paddles.y2 = (PANEL_HEIGHT / 2 - paddles.PADDLE_HEIGHT / 2);
        }
        if ( xBall >= PANEL_WIDTH ){
            Score.score1++;
            xBall = PANEL_WIDTH / 2 - BALL_WIDTH / 2;
            yBall = PANEL_HEIGHT / 2 - BALL_HEIGHT / 2;
            firstSpeed();
        }

        xBall = xBall + xBallSpeed;
        yBall = yBall + yBallSpeed;
        



    }
    
    
}
