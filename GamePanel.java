import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.Timer;


public class GamePanel extends JPanel implements ActionListener{
    Ball ball;
    Paddle paddleS;
    Timer timer;
    final int PANEL_WIDTH = 900;
    final int PANEL_HEIGHT = 500;
    final int PADDLE_HEIGHT = 120;
    final int PADDLE_WIDTH = 25;
    final int DELAY = 25;
    final int MAX_SCORE;
    

    GamePanel(int maxScore){
        MAX_SCORE = maxScore;
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(PANEL_WIDTH,PANEL_HEIGHT));
        paddleS = new Paddle((PANEL_HEIGHT / 2 - PADDLE_HEIGHT / 2), PADDLE_HEIGHT, PADDLE_WIDTH, PANEL_HEIGHT, PANEL_WIDTH);
        ball = new Ball(paddleS, PANEL_HEIGHT, PANEL_WIDTH);
        addKeyListener(paddleS);
        requestFocusInWindow();
        timer = new Timer(DELAY, this);
        timer.start();
        
    }

    public void run(){

    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        if ( Score.score1 >= MAX_SCORE ){
            g2d.setColor(Color.white);
            g2d.setFont( new Font("Ink Free",Font.BOLD, 40));
            FontMetrics metrics1 = getFontMetrics(g2d.getFont());
            g2d.drawString("Score1: "+ Score.score1 + " Score2: "+ Score.score2 + ", First Player Won!", (PANEL_WIDTH - metrics1.stringWidth(" Score1: "+Score.score1 + "Score2: "+ Score.score2+ ", First Player Won!"))/2, PANEL_HEIGHT / 2);

        }else if (Score.score2 >= MAX_SCORE ){
            g2d.setColor(Color.white);
            g2d.setFont( new Font("Ink Free",Font.BOLD, 40));
            FontMetrics metrics1 = getFontMetrics(g2d.getFont());
            g2d.drawString("Score1: "+ Score.score1 + " Score2: "+ Score.score2 + ", Second Player Won!", (PANEL_WIDTH - metrics1.stringWidth(" Score1: "+Score.score1 + "Score2: "+ Score.score2+ ", Second Player Won!"))/2, PANEL_HEIGHT / 2);

        }else{
            paddleS.draw(g2d);
            ball.draw(g2d);
            g2d.setColor(Color.red);
            g2d.setFont( new Font("Ink Free",Font.BOLD, 40));
            FontMetrics metrics1 = getFontMetrics(g2d.getFont());
            g2d.drawString("Score1: "+ Score.score1 + " Score2: "+ Score.score2, (PANEL_WIDTH - metrics1.stringWidth(" Score1: "+Score.score1 + "Score2: "+ Score.score2))/2, g2d.getFont().getSize());

        }

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if ( e.getSource() == timer ){
            repaint();
        }
    }
    
}
