import java.awt.*;

public class Numbers extends Block{

    private int value;

    public Numbers (double x , double y, double width, double height, Color c)
    {
        super(x, y, width, height, c);
    }

    public void moveLeft(boolean movingLeft)
    {
        if(movingLeft)
        {
            if(getX() > 90)
            {
                x = x - 110;
            }
            else
            {
                x = 90;
            }
        }
        else
        {
            if(getX() < 420)
            {
                x = x + 110;
            }
            else {
                x = 420;
            }
        }

        Numbers num = new Numbers(0, 0,
                100, 100, Color.BLACK);
        GamePanel.addToArray(num);
    }

    public void moveUp(boolean movingUp)
    {
        if(movingUp)
        {
            if(getY() > 290)
            {
                y = y - 110;
            }
            else
            {
                y = 290;
            }
        }
        else
        {
            if(getY() < 620)
            {
                y = y + 110;
            }
            else {
                y = 620;
            }
        }

        Numbers num = new Numbers(0, 0,
                100, 100, Color.BLACK);
        GamePanel.addToArray(num);
    }

}

