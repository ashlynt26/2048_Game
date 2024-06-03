import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartScreen extends JPanel {
    protected JButton b1;
    public static JFrame frame = new JFrame("StartScreen");


    public StartScreen() {
        ImageIcon middleButtonIcon = createImageIcon("buttonImage.png");
        //adding a new image to pop up at the start (instructions)

        b1 = new JButton(middleButtonIcon);
        b1.setVerticalTextPosition(AbstractButton.BOTTOM);
        b1.setHorizontalTextPosition(AbstractButton.CENTER);
        //setting the position of the given button

        //Listen for actions on button 1
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                frame.setVisible(false);
            }
        });
        add(b1);
        //adding the button and making it disappear when clicked on

        setPreferredSize(new Dimension(1150, 250));

        // Add a border to the panel to see its boundaries
        setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK));
    }


    /** Returns an ImageIcon, or null if the path was invalid. */
    protected static ImageIcon createImageIcon(String path) {
        java.net.URL imgURL = StartScreen.class.getResource(path);
        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;

        }
    }

    private static void createAndShowGUI() {

        //Create and set up the window.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Create and set up the content pane.
        StartScreen newContentPane = new StartScreen();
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
    //creating the frame and button --> calling it to appear
}
