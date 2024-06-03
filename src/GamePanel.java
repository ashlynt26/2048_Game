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
            //Fillipo Rasetta Moini helped remove the font type error (TimesRoman)
            text1 = new Font("TimesRoman", Font.BOLD, 110);
            text2 = new Font("TimesRoman", Font.PLAIN, 22);

            try
            {
                img = ImageIO.read(new File(filename));
            }
            catch (Exception e)
            {
                System.out.println(e);
            }

            //creating the background features, white blocks and grid to move on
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

            //initializes the first block in a random starting place
            int random1 = (int) (Math.random() * 4);
            int random2 = (int) (Math.random() * 4);
            Number startNumber = new Number(random1, random2,
                    100, 100, Color.BLACK);
            numberArray[random1][random2] = startNumber;

            //key events to respond to user clicks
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
                    //will call the repaint() method after every key click
                    //blocks should move and so must be redrawn on the screen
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

    // then adds to the array of stored blocks
    //this method adds a new block to the grid in a random, empty position
    public void addToArray() {
        while(true) {
            int random3 = (int) (Math.random() * 4);
            int random4 = (int) (Math.random() * 4);
            Number num = new Number(random3, random4,
                    100, 100, Color.BLACK);

            if(numberArray[random3][random4] == null)
            {
                numberArray[random3][random4] = num;
                break;
            }
        }
    }

    //if the entire screen is full --> the game over screen pops up + stops game
    //slightly modified version, even if a move is still possible but screen is full will end
    public boolean gameOver()
    {
        int count = 0;
        for (int r = 0; r < numberArray.length; r++)
        {
            for (int c = 0; c < numberArray[0].length; c++)
            {
                if(numberArray[r][c] == null)
                {
                    count++;
                }
            }
        }
        return count == 0;
    }

    public void moveLeft(boolean movingLeft)
    {
        //movement for each of the blocks, has to update the grid storing + each blocks x/y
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
                            if(numberArray[r][c].getValue() == 2048)
                            {
                                //if the user gets to 2048 value --> win screen pops up
                                //game will end here
                                WinScreen.main(null);
                            }
                            if (numberArray[r][c - 1] != null) {
                                if (numberArray[r][c - 1].getValue() == numberArray[r][c].getValue()) {
                                    numberArray[r][c] = null;
                                    numberArray[r][c - 1] = numberArray[r][c - 1].merge();
                                    moved = true;
                                }
                                //if both of the values are the same and next to each other of 2 blocks
                                //they will merge together using the merge() method
                            }
                            else
                            {
                                numberArray[r][c - 1] = numberArray[r][c];
                                numberArray[r][c] = null;
                                numberArray[r][c - 1].leftX();
                                moved = true;
                                //if the space next to a block in the given direction is empty the block
                                //will shift into that space as far as possible to the end of the screen
                            }
                        }
                    }
                }
            }
        }
        else
        //same as above in the right direction
        {
            for (int r = 0; r < numberArray.length; r++) {
                for (int c = 0; c < numberArray[0].length; c++)
                {
                    if (c < numberArray[0].length-1)
                    {
                        if(numberArray[r][c] != null)
                        {
                            if(numberArray[r][c].getValue() == 2048)
                            {
                                WinScreen.main(null);
                            }
                            if(numberArray[r][c+1] != null)
                            {
                                if(numberArray[r][c+1].getValue() == numberArray[r][c].getValue())
                                {
                                    numberArray[r][c] = null;
                                    numberArray[r][c+1] = numberArray[r][c+1].merge();
                                    moved = true;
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
            addToArray();
            //if the block is "moved" a new block has to be created in a random space
            //calls the addToArray() method
        }
        if(gameOver())
        {
            LoseScreen.main(null);
            //checking if the entire grid is full with the gameOver() method
            //will call the loseScreen() method to end the game
        }
    }

    //same as above, movement for the up and down directions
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
                            if(numberArray[r][c].getValue() == 2048)
                            {
                                WinScreen.main(null);
                            }
                            if(numberArray[r-1][c] != null)
                            {
                                if(numberArray[r-1][c].getValue() == numberArray[r][c].getValue())
                                {
                                    numberArray[r][c] = null;
                                    numberArray[r-1][c] = numberArray[r-1][c].merge();
                                    moved = true;
                                }
                            }
                            else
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
                            if(numberArray[r][c].getValue() == 2048)
                            {
                                WinScreen.main(null);
                            }
                            if(numberArray[r+1][c] != null)
                            {
                                if(numberArray[r+1][c].getValue() == numberArray[r][c].getValue())
                                {
                                    numberArray[r][c] = null;
                                    numberArray[r+1][c] = numberArray[r+1][c].merge();
                                    moved = true;
                                }
                            }
                            else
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
        }
        if(moved)
        {
         addToArray();
        }
        if(gameOver())
        {
            LoseScreen.main(null);
        }
    }

    //this method is to paint or create all the images/animations on the screen
    @Override
        protected void paintComponent(Graphics g)
        {
            //drawing in the background + colors
            if (img != null)
            {
                g.drawImage(img, 0,0, getWidth(), getHeight(), null);
            }
            else{
                g.setColor(new Color(253, 220, 229));
                g.fillRect(0,0, this.getParent().getWidth(), this.getParent().getHeight());
            }

            //each individual block in the background
            for(Block b : blockList)
            {
                b.paintSelf(g);
            }

            //creates the text shown at the top of the board
            String str1 = "2048";
            g.setFont(text1);
            g.setColor(Color.BLACK); //Sets the color of the font
            g.drawString(str1, 65, 175);

            String str2 = "Join the tiles, get to 2048!";
            g.setFont(text2);
            g.setColor(Color.BLACK); //Sets the color of the font
            g.drawString(str2, 75, 215);

            //for every number block in the number array that is not null --> shown on screen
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

