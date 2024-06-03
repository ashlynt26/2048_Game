import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Block extends Rectangle2D.Double{
        private Color c;
        private final int value;

    //squares are rectangles
    //using the Rectangle2D.Double parent class to help create the blocks
        public Block (double x, double y , double width, double height, Color color)
        {
            super(x, y, width, height);
            this.c = color;
            this.value = 2;
            //sets the base value to 2
        }

    public Block (double x, double y , double width, double height,int _value)
    {
        //separate constructor for the blocks when merged --> values correspond to colors
        super(x, y, width, height);
        value = _value * 2;
        if(value == 4)
        {
            c = new Color(250, 134, 161);
        }
        else if(value == 8)
        {
            c = new Color(248, 61, 181);
        }
        else if(value == 16)
        {
            c = new Color(228, 96, 236);
        }
        else if(value == 32)
        {
            c = new Color(213, 143, 243);
        }
        else if(value == 64)
        {
            c = new Color(159, 133, 245);
        }
        else if(value == 128)
        {
            c = new Color(143, 138, 238);
        }
        else if(value == 256)
        {
            c = new Color(149, 208, 255);
        }
        else if(value == 512)
        {
            c = new Color(181, 255, 244);
        }
        else if(value == 1024)
        {
            c = new Color(150, 241, 195);
        }
        else if(value == 2048)
        {
            c = new Color(250, 211, 58);
        }

    }
    public int getValue()
    {
        return value;
    }
    // a getter to return the value of a given block


        public void paintSelf(Graphics g)
        {
            g.setColor(c);
            g.fillRect((int)getX(), (int)getY(), (int)getWidth(), (int)getHeight());

        }

    }
