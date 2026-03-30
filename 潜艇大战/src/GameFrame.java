import javax.swing.JFrame;

public class GameFrame extends JFrame {

    private static final int FRAME_WIDTH = 1024;
    private static final int FRAME_HEIGHT = 720;

    public GameFrame() {
        super("Submarine Battle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        GamePanel gamePanel = new GamePanel(FRAME_WIDTH, FRAME_HEIGHT);
        setContentPane(gamePanel);
        pack();
        setLocationRelativeTo(null);
        gamePanel.requestFocusInWindow();
    }
}

