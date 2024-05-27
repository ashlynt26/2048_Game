import components.StartScreen;

public class Main {
    public static void main(String[] args)
    {
        BackFrame frame = new BackFrame("2048 Game");
        GamePanel panel = new GamePanel("");
        frame.add(panel);
        frame.setVisible(true);
        StdAudio.playInBackground("soundFile.wav");
        StartScreen.main(args);

    }
}