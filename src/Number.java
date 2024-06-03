import java.awt.*;

public class Number extends Block{

    private Color c;

    public Number(double r, double c, double width, double height, Color color)
    {
        //call to the parent Block class constructor
        super(0, 0, width, height, color);
        //two calls to methods to translate rows/columns to x and y coordinates of blocks
        colToX((int)c);
        rowToY((int)r);

    }

    public Number(double x , double y, double width, double height, int value)
    {
        super(x, y, width, height, value);
    }

    //merge method to return a new number with an updated value and color
    public Number merge()
    {
        return new Number(x,y,width,height,getValue());
    }

    //method translates the column number for a given number block to an x coordinate
    public void colToX(int random1)
    {
        if(random1 == 0)
        {
            x = 90;
        }
        else if(random1 == 1)
        {
            x = 200;
        }
        else if(random1 == 2)
        {
            x = 310;
        }
        else
        {
            x = 420;
        }
    }

    //method translates the row number for a given number block to a y coordinate
    public void rowToY(int random2)
    {
        if(random2 == 0)
        {
            y = 290;
        }
        else if(random2 == 1)
        {
            y = 400;
        }
        else if(random2 == 2)
        {
            y = 510;
        }
        else
        {
            y = 620;
        }
    }

    //all of these methods help with the movement of a block
    //update coordinates of the number blocks --> moving them one space in given direction
    public void rightX()
    {
        if(x < 420)
        {
            x += 110;
        }
    }
    public void leftX()
    {
        if(x > 90)
        {
            x -= 110;
        }
    }

    public void upY()
    {
        if(y > 290)
        {
            y -= 110;
        }
    }

    public void downY()
    {
        if(y < 620)
        {
            y += 110;
        }
    }


    @Override
    public void paintSelf(Graphics g)
    {
        super.paintSelf(g);

        g.setColor (Color.WHITE); //Sets the color of the font
        int size = 0;
        //based upon the value the font size has to be changed so that it fits in the blocks
        if(getValue() == 2 || getValue() == 4 || getValue() == 8)
        {
            size = 100;
        }
        else if(getValue() == 16 || getValue() == 32 || getValue() == 64)
        {
            size = 70;
        }
        else if(getValue() == 128 || getValue() == 256 || getValue() == 512)
        {
            size = 45;
        }
        else if(getValue() == 1024 || getValue() == 2048)
        {
            size = 25;
        }
        Font text = new Font("TimesRoman", Font.PLAIN, size);
        g.setFont(text);
        g.drawString(Integer.toString(getValue()), (int)x+20, (int)y+80);
        //drawing the font on the blocks in the correct place

    }

}

