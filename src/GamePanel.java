import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

public class GamePanel extends JPanel{
    private BufferedImage img;

    private final Font text1;
    private final Font text2;

    private final Number[][] numberArray = new Number[4][4];

    private final ArrayList<Block> blockList = new ArrayList<>();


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

            Block bigBlock = new Block(75, 275, 460, 460, Color.BLACK);
            blockList.add(bigBlock);

            int y = 180;
            for(int r = 0; r < 4; r++)
            {
                int x = 90;
                y+= (100+10);
                for(int c = 0; c < 4; c++)
                {
                    Block smallBlock = new Block(x, y, 100, 100, Color.WHITE);
                    blockList.add(smallBlock);
                    x+= (100+10);
                }
            }

           /* int random1 = (int) (Math.random() * 4);
            int random2 = (int) (Math.random() * 4);
            Number number = new Number(0, 0,
                    100, 100, Color.BLACK);
            number = new Number(number.setX(random1), number.setY(random2),
                    100, 100, Color.BLACK);
            numberArray[random1][random2] = number; */

            Number number1 = new Number(90, 290, 100, 100, Color.BLACK);
            Number number2 = new Number(200,290,100,100,Color.BLACK);
            numberArray[0][0] = number1;
            numberArray[0][1] = number2;


           addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    System.out.println("Key pressed");
                    if (e.getKeyCode() == KeyEvent.VK_LEFT)
                    {
                        moveLeft(true);
                        System.out.println("Left movement code will go here.");
                    }
                    if (e.getKeyCode() == KeyEvent.VK_RIGHT)
                    {
                        moveLeft(false);
                        System.out.println("Right movement code will go here.");
                    }
                    if (e.getKeyCode() == KeyEvent.VK_UP)
                    {
                        moveUp(true);
                        System.out.println("Up movement code will go here.");
                    }
                    if (e.getKeyCode() == KeyEvent.VK_DOWN)
                    {
                        moveUp(false);
                        System.out.println("Down movement code will go here.");
                    }
                    repaint();
                }
            });
            setFocusable(true);


            Timer timer = new Timer(5, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    repaint();
                }
            });
            timer.start();

        }

    public void addToArray() {
        int random3;
        int random4;
        while(true) {
            random3 = (int) (Math.random() * 4);
            random4 = (int) (Math.random() * 4);
            Number num = new Number(0, 0,
                    100, 100, Color.BLACK);
            num = new Number(num.setX(random3), num.setY(random4),
                    100, 100, Color.BLACK);

            if(numberArray[random3][random4] == null)
            {
                numberArray[random3][random4] = num;
                break;
            }
        }
    }

    public void moveLeft(boolean movingLeft)
    {
        boolean moved = false;
        if(movingLeft)
        {
            for (int r = 0; r < numberArray.length; r++) {
                for (int c = numberArray[0].length-1; c >= 0; c--)
                {
                    if (c != 0)
                    {
                        if(numberArray[r][c] != null)
                        {
                            numberArray[r][c-1] = numberArray[r][c];
                            numberArray[r][c] = null;
                            numberArray[r][c-1].leftX();
                            moved = true;
                        }
                    }
                }
            }
        }
        else
        {
            for (int r = 0; r < numberArray.length; r++) {
                for (int c = 0; c < numberArray[0].length; c++)
                {
                    if (c < numberArray[0].length-1)
                    {
                        if(numberArray[r][c] != null)
                        {
                            if(numberArray[r][c+1] != null)
                            {
                                if(numberArray[r][c+1].getValue() == numberArray[r][c].getValue())
                                {
                                    numberArray[r][c] = null;
                                    numberArray[r][c+1] = numberArray[r][c+1].merge();
                                    moved = true;
                                }
                                else
                                {
                                    moved = false;
                                }
                            }
                            else
                            {
                                numberArray[r][c+1] = numberArray[r][c];
                                numberArray[r][c] = null;
                                numberArray[r][c+1].rightX();
                                moved = true;
                            }
                        }
                    }
                }
            }
        }
        if(moved)
        {
        // addToArray();
        }
    }

    public void moveUp(boolean movingUp)
    {
        boolean moved = false;
        if(movingUp)
        {
            for (int r = numberArray.length-1; r >= 0; r--)
            {
                for (int c = 0; c < numberArray[0].length; c++)
                {
                    if (r != 0)
                    {
                        if(numberArray[r][c] != null)
                        {
                            numberArray[r-1][c] = numberArray[r][c];
                            numberArray[r][c] = null;
                            numberArray[r-1][c].upY();
                            moved = true;
                        }
                    }
                }
            }
        }
        else
        {
            for (int r = 0; r < numberArray.length; r++)
            {
                for (int c = numberArray[0].length-1; c >= 0; c--)
                {
                    if (r < numberArray.length-1)
                    {
                        if(numberArray[r][c] != null)
                        {
                            numberArray[r+1][c] = numberArray[r][c];
                            numberArray[r][c] = null;
                            numberArray[r+1][c].downY();
                            moved = true;
                        }
                    }
                }
            }
        }
        if(moved)
        {
         //  addToArray();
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
            g.setColor(Color.BLACK); //Sets the color of the font
            g.drawString(str2, 75, 215);

            for(Number[] n : numberArray)
            {
                for(Number nums : n)
                {
                    if(nums != null)
                    {
                        nums.paintSelf(g);
                    }
                }
            }


        }


}

