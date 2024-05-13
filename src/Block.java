import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Block extends Rectangle2D.Double{
        private Color color;

        public Block (double x, double y , double width, double height, Color c)
        {
            super(x, y, width, height);
            this.color = c;
        }

        public Block (double x, double y , double width, double height)
        {
            super(x, y, width, height);
            color = getRandomColor();
        }

        private Color getRandomColor()
        {
            //0 - 255
            int r = (int)(Math.random() * 256);
            int g = (int)(Math.random() * 256);
            int b = (int)(Math.random() * 256);
            Color temp = new Color(r, g, b);
            return temp;
        }

        public void paintSelf(Graphics g)
        {
            g.setColor(color);
            g.fillRect((int)getX(), (int)getY(), (int)getWidth(), (int)getHeight());

        }

    }
