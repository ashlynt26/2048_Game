import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

public class GamePanel extends JPanel{
    private BufferedImage img;

    private final Font text1;
    private final Font text2;

    private Block bigBlock;
    private Block smallBlock;

    //private Paddle paddle;
    //private Ball ball;

    private final ArrayList<Block> blockList = new ArrayList<Block>();

        public GamePanel(String filename)
        {
            text1 = new Font("ClearSansBold", Font.BOLD, 110);
            text2 = new Font("ClearSansBold", Font.PLAIN, 22);


            try
            {
                img = ImageIO.read(new File(filename));
            }
            catch (Exception e)
            {
                System.out.println(e);
            }

            bigBlock = new Block(75, 275, 460, 460, Color.BLACK);
            blockList.add(bigBlock);

            int y = 180;
            for(int r = 0; r < 4; r++)
            {
                int x = 90;
                y+= (100+10);
                for(int c = 0; c < 4; c++)
                {
                    smallBlock = new Block(x,y, 100, 100, Color.WHITE);
                    blockList.add(smallBlock);
                    x+= (100+10);
                }
            }

           /* paddle = new Paddle(600/2 - blockWidth, 800 * 0.9 - blockHeight,
                    blockWidth * 2, blockHeight/2, Color.BLACK);

           ball = new Ball(600/2 - blockWidth/4, 800/2, blockWidth/2, blockWidth/2);

           addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    System.out.println("Key pressed");
                    if (e.getKeyCode() == KeyEvent.VK_LEFT)
                    {
                        paddle.move(true);
                        System.out.println("Left movement code will go here.");
                    }
                    if (e.getKeyCode() == KeyEvent.VK_RIGHT)
                    {
                        paddle.move(false);
                        System.out.println("Right movement code will go here.");
                    }
                    repaint();
                }
            });
            setFocusable(true);

            */

            Timer timer = new Timer(10, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                   // updateGame();
                    repaint();
                }
            });
            timer.start();

        }


        @Override
        protected void paintComponent(Graphics g)
        {
            if (img != null)
            {
                g.drawImage(img, 0,0, getWidth(), getHeight(), null);
            }
            else{
                g.setColor(new Color(253, 220, 229));
                g.fillRect(0,0, this.getParent().getWidth(), this.getParent().getHeight());
            }

            for(Block b : blockList)
            {
                b.paintSelf(g);
            }

            String str1 = "2048";
            g.setFont(text1);
            g.setColor(Color.BLACK); //Sets the color of the font
            g.drawString(str1, 65, 175);

            String str2 = "Join the tiles, get to 2048!";
            g.setFont(text2);
            g.setColor (Color.BLACK); //Sets the color of the font
            g.drawString(str2, 75, 215);


            // paddle.paintSelf(g);
           // ball.paintSelf(g);

        }
/*
        public void updateGame()
        {
            Rectangle2D.Double futureBounds = ball.project();
            if(futureBounds.intersects(paddle.getBounds()) || futureBounds.getY() < 0)
            {
                ball.bounceVertically();
            }
            else if(futureBounds.getX() < 0 || futureBounds.getX() > 600 - ball.getWidth())
            {
                ball.bounceHorizontally();
            }

            ball.update();
        }
 */
    }
