import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//this class is very similar to the StartScreen, essentially the same features
public class WinScreen extends JPanel {
    protected JButton b1;
    public static JFrame frame = new JFrame("WinScreen");

    public WinScreen() {

        b1 = new JButton("Congratulations, you won!!!");
        b1.setVerticalTextPosition(AbstractButton.BOTTOM);
        b1.setHorizontalTextPosition(AbstractButton.CENTER);

        //Listen for actions on button 1
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                System.exit(0);
            }
        });
        add(b1);
        //closes the entire game application when clicked

        setPreferredSize(new Dimension(400, 100));

        // Add a border to the panel to see its boundaries
        setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK));
    }

    private static void createAndShowGUI() {

        //Create and set up the window.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Create and set up the content pane.
        WinScreen newContentPane = new WinScreen();
        newContentPane.setOpaque(true); //content panes must be opaque
        frame.setContentPane(newContentPane);
        frame.setLocationRelativeTo(null);

        //Display the window.
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}
