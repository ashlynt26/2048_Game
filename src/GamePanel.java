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

    private Numbers number;
    private static Numbers[][] numberArray = new Numbers[4][4];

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

           number = new Numbers(90, 620,
                    100, 100, Color.BLACK);
            int random1 = (int) (Math.random() * 4);
            int random2 = (int) (Math.random() * 4);
            numberArray[random1][random2] = number;


           addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    System.out.println("Key pressed");
                    if (e.getKeyCode() == KeyEvent.VK_LEFT)
                    {
                        number.moveLeft(true);
                        System.out.println("Left movement code will go here.");
                    }
                    if (e.getKeyCode() == KeyEvent.VK_RIGHT)
                    {
                        number.moveLeft(false);
                        System.out.println("Right movement code will go here.");
                    }
                    if (e.getKeyCode() == KeyEvent.VK_UP)
                    {
                        number.moveUp(true);
                        System.out.println("Up movement code will go here.");
                    }
                    if (e.getKeyCode() == KeyEvent.VK_DOWN)
                    {
                        number.moveUp(false);
                        System.out.println("Down movement code will go here.");
                    }
                    repaint();
                }
            });
            setFocusable(true);


            Timer timer = new Timer(5, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                   // updateGame();
                    repaint();
                }
            });
            timer.start();

        }

    public static void addToArray(Numbers num) {
        int random3 = (int) (Math.random() * 4);
        int random4 = (int) (Math.random() * 4);
        int x;
        int y;
        if(random3 == 0)
        {
            x = 90;
        }
        if(random3 == 1)
        {
            x = 200;
        }
        if(random3 == 2)
        {
            x = 310;
        }
        else
        {
            x = 420;
        }

        if(random4 == 0)
        {
            y = 290;
        }
        if(random4 == 1)
        {
            y = 400;
        }
        if(random4 == 2)
        {
            y = 510;
        }
        else
        {
            y = 620;
        }
        num = new Numbers(x, y,
                100, 100, Color.BLACK);
        while(true) {
            if(numberArray[random3][random4] == null)
            {
                numberArray[random3][random4] = num;
                break;
            }
            random3 = (int) (Math.random() * 4);
            random4 = (int) (Math.random() * 4);
            if(random3 == 0)
            {
                x = 90;
            }
            if(random3 == 1)
            {
                x = 200;
            }
            if(random3 == 2)
            {
                x = 310;
            }
            else
            {
                x = 420;
            }

            if(random4 == 0)
            {
                y = 290;
            }
            if(random4 == 1)
            {
                y = 400;
            }
            if(random4 == 2)
            {
                y = 510;
            }
            else
            {
                y = 620;
            }
            num = new Numbers(x, y,
                    100, 100, Color.BLACK);
        }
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

            for(Numbers[] n : numberArray)
            {
                for(Numbers nums : n)
                {
                    if(nums != null)
                    {
                        nums.paintSelf(g);
                    }
                }
            }


        }

    }
