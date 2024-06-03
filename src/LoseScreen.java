import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//this class is very similar to the StartScreen, essentially the same features
public class LoseScreen extends JPanel {
    protected JButton b2;
    public static JFrame frame = new JFrame("LoseScreen");

    public LoseScreen() {

        b2 = new JButton("You lost, better luck next time!");
        b2.setVerticalTextPosition(AbstractButton.BOTTOM);
        b2.setHorizontalTextPosition(AbstractButton.CENTER);

        //Listen for actions on button 2
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                System.exit(0);
            }
        });
        add(b2);
        //closes the entire game application when clicked, game over

        setPreferredSize(new Dimension(400, 100));

        // Add a border to the panel to see its boundaries
        setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK));
    }

    private static void createAndShowGUI() {

        //Create and set up the window.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Create and set up the content pane.
        LoseScreen newContentPane = new LoseScreen();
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

