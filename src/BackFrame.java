import javax.swing.*;
import java.awt.*;

public class BackFrame extends JFrame{
        public BackFrame(String title)
        {
            //creates the main frame, background and screen
            super(title);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            Dimension d = new Dimension(600,800);
            setSize(d);
            setResizable(false);
            Toolkit tk = getToolkit();
            tk.beep();
            Dimension screenSize = tk.getScreenSize();
            setLocation((int) screenSize.getWidth() / 2 - getWidth() / 2,
                    (int) screenSize.getHeight() / 2 - getHeight() / 2);


        }
    }
