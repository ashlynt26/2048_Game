import java.awt.*;

public class Number extends Block{

    private Color c;

    public Number(double x , double y, double width, double height, Color c)
    {
        super(x, y, width, height, c);
    }

    public Number(double x , double y, double width, double height, int value)
    {
        super(x, y, width, height, value);
    }


    public Number merge()
    {
        return new Number(x,y,width,height,getValue());
    }

    public double setX(int random1)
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
        return x;
    }

    public double setY(int random2)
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
        return y;
    }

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
        Font text = new Font("ClearSansBold", Font.PLAIN, 100);
        g.setFont(text);
        g.drawString(Integer.toString(getValue()), (int)x+20, (int)y+80);

    }

}

