import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel implements KeyListener {

    private static final int GAME_LOOP_DELAY_MS = 16;
    private static final int SUBMARINE_SPAWN_DELAY_MS = 2000;
    private static final int DROP_COOLDOWN_MS = 450;

    private final int panelWidth;
    private final int panelHeight;
    private final int waterSurfaceY;
    private final Ship ship;
    private final BufferedImage backgroundImage;
    private final List<Submarine> submarines = new ArrayList<>();
    private final List<DepthCharge> depthCharges = new ArrayList<>();
    private final List<Explosion> explosions = new ArrayList<>();
    private final Timer gameLoopTimer;
    private final Timer submarineSpawnTimer;

    private boolean leftPressed;
    private boolean rightPressed;
    private long lastDropTime;
    private int destroyedSubmarineCount;

    public GamePanel(int width, int height) {
        this.panelWidth = width;
        this.panelHeight = height;
        this.waterSurfaceY = (int) (height * 0.35);
        setPreferredSize(new Dimension(width, height));
        setFocusable(true);
        addKeyListener(this);
        setDoubleBuffered(true);
        backgroundImage = ImageLibrary.loadImage("background.png");
        int shipStartX = width / 2;
        int shipY = waterSurfaceY - ImageLibrary.loadImage("ship0.png").getHeight() + 10;
        ship = new Ship(shipStartX, shipY, width);

        gameLoopTimer = new Timer(GAME_LOOP_DELAY_MS, event -> runGameLoop());
        submarineSpawnTimer = new Timer(SUBMARINE_SPAWN_DELAY_MS, event -> spawnSubmarine());
        gameLoopTimer.start();
        submarineSpawnTimer.start();
    }

    private void runGameLoop() {
        handleInput();          // 1. 处理战舰移动按键
        updateDepthCharges();   // 2. 炸弹位置更新与出界移除
        updateSubmarines();     // 3. 潜艇位置更新与出界移除
        updateExplosions();     // 4. 更新爆炸动画帧状态
        detectCollisions();     // 5. 核心碰撞检测算法
        ship.tickAnimation();   // 6. 战舰动画步进
        repaint();              // 7. 触发 paintComponent 重绘界面
    }

    private void handleInput() {
        if (leftPressed) {
            ship.moveLeft();
        }
        if (rightPressed) {
            ship.moveRight();
        }
    }

    private void updateDepthCharges() {
        Iterator<DepthCharge> iterator = depthCharges.iterator();
        while (iterator.hasNext()) {
            DepthCharge depthCharge = iterator.next();
            depthCharge.updatePosition();
            if (depthCharge.isOutOfBounds(panelHeight)) {
                iterator.remove();
            }
        }
    }

    private void updateSubmarines() {
        Iterator<Submarine> iterator = submarines.iterator();
        while (iterator.hasNext()) {
            Submarine submarine = iterator.next();
            submarine.updatePosition();
            if (submarine.isOutOfBounds()) {
                iterator.remove();
            }
        }
    }

    private void updateExplosions() {
        Iterator<Explosion> iterator = explosions.iterator();
        while (iterator.hasNext()) {
            Explosion explosion = iterator.next();
            explosion.updateAnimation();
            if (explosion.isFinished()) {
                iterator.remove();
            }
        }
    }

    private void detectCollisions() {
        Iterator<DepthCharge> depthChargeIterator = depthCharges.iterator();
        while (depthChargeIterator.hasNext()) {
            DepthCharge depthCharge = depthChargeIterator.next();
            boolean hitDetected = false;
            Iterator<Submarine> submarineIterator = submarines.iterator();
            while (submarineIterator.hasNext()) {
                Submarine submarine = submarineIterator.next();
                if (depthCharge.getHitBox().intersects(submarine.getHitBox())) {
                    depthChargeIterator.remove();
                    submarineIterator.remove();
                    createExplosion(submarine);
                    destroyedSubmarineCount++;
                    hitDetected = true;
                    break;
                }
            }
            if (hitDetected) {
                break;
            }
        }
    }

    private void createExplosion(Submarine submarine) {
        int centerX = submarine.getX() + submarine.getWidth() / 2;
        int centerY = submarine.getY() + submarine.getHeight() / 2;
        explosions.add(new Explosion(centerX, centerY));
    }

    private void spawnSubmarine() {
        int simultaneousLimit = 5;
        if (submarines.size() >= simultaneousLimit) {
            return;
        }
        submarines.add(new Submarine(panelWidth, waterSurfaceY, panelHeight));
    }

    private void dropDepthCharge() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastDropTime < DROP_COOLDOWN_MS) {
            return;
        }
        lastDropTime = currentTime;
        int startX = ship.getX() + ship.getWidth() / 2;
        int startY = ship.getY() + ship.getHeight();
        depthCharges.add(new DepthCharge(startX, startY));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics.create();
        graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics2D.drawImage(backgroundImage, 0, 0, panelWidth, panelHeight, null);
        drawSeaBoundary(graphics2D);
        ship.draw(graphics2D);
        for (Submarine submarine : submarines) {
            submarine.draw(graphics2D);
        }
        for (DepthCharge depthCharge : depthCharges) {
            depthCharge.draw(graphics2D);
        }
        for (Explosion explosion : explosions) {
            explosion.draw(graphics2D);
        }
        drawHud(graphics2D);
        graphics2D.dispose();
    }

    private void drawSeaBoundary(Graphics2D graphics2D) {
        graphics2D.setColor(new Color(0, 77, 153, 90));
        int seaHeight = panelHeight - waterSurfaceY;
        graphics2D.fillRect(0, waterSurfaceY, panelWidth, seaHeight);
    }

    private void drawHud(Graphics2D graphics2D) {
        graphics2D.setColor(Color.WHITE);
        graphics2D.setFont(new Font("SansSerif", Font.BOLD, 20));
        String scoreLabel = "Destroyed Submarines: " + destroyedSubmarineCount;
        graphics2D.drawString(scoreLabel, 15, 30);
        graphics2D.setFont(new Font("SansSerif", Font.PLAIN, 16));
        graphics2D.drawString("Controls: ← → move, Space drop depth charge", 15, 55);
    }

    @Override
    public void keyPressed(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = true;
        } else if (event.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        } else if (event.getKeyCode() == KeyEvent.VK_SPACE) {
            dropDepthCharge();
        }
    }

    @Override
    public void keyReleased(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = false;
        } else if (event.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent event) {
        // no-op
    }
}

