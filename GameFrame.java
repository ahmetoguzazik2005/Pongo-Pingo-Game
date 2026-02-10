import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.*;

public class GameFrame extends JFrame {
    GameFrame(int maxScore){
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        GamePanel panel = new GamePanel(maxScore);
        add(panel);
        pack();
        setVisible(true);
        setResizable(false);
        panel.requestFocusInWindow(); 
    }
    
}
