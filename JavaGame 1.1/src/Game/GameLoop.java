package Game; /******************************************************************************
 Creates game loop, updates game state, and handles game logic
 * calls repaint().
 ******************************************************************************/

public class GameLoop implements Runnable {
    private final Thread gameThread;
    private final GamePanel game;

    private double delta;
    private final int fps;
    private double drawInterval;
    private long timer;
    private long drawCount;

    private long lastTime;
    private long currentTime;

    public GameLoop(GamePanel game) {
        this.game = game;
        this.gameThread = new Thread(this);
        this.gameThread.start();

        this.delta = 0;
        this.fps = 60;
        this.drawInterval = 1000000000 / fps;
        this.timer = 0;
        this.drawCount = 0;

        this.lastTime = System.nanoTime();
        this.currentTime = currentTime;
    }

    @Override
    public void run() {
        System.out.println("Game Loop Started");

        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                game.update();
                game.repaint();
                delta--;
                drawCount++;
            }

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
