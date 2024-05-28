package components;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class StartScreen extends JPanel implements ActionListener {
    protected JButton b1;

    public StartScreen() {
        ImageIcon middleButtonIcon = createImageIcon("buttonImage.png");

        b1 = new JButton("Ready to start!", middleButtonIcon);
        b1.setVerticalTextPosition(AbstractButton.BOTTOM);
        b1.setHorizontalTextPosition(AbstractButton.CENTER);

        b1.setMnemonic(KeyEvent.VK_M);
        b1.setActionCommand("disable");


        //Listen for actions on buttons 1 and 3.
        b1.addActionListener(this);
        add(b1);

        setPreferredSize(new Dimension(300, 400));

        // Add a border to the panel to see its boundaries
        setBorder(BorderFactory.createLineBorder(java.awt.Color.BLUE));
    }

    public void actionPerformed(ActionEvent e) {
        b1.setEnabled(!"close".equals(e.getActionCommand()));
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
        JFrame frame = new JFrame("StartScreen");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Create and set up the content pane.
        StartScreen newContentPane = new StartScreen();
        newContentPane.setOpaque(true); //content panes must be opaque
        frame.setContentPane(newContentPane);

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
