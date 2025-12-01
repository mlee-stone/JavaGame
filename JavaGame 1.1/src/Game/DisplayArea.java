package Game; /******************************************************************************
 * Sets up the display window and game panel.
 * Holds the tile size and screen dimensions and calculates the tile layout.
 * Implements a singleton pattern to ensure only one instance of the display

******************************************************************************/

import javax.swing.*;
import java.awt.Toolkit;

// Game.DisplayArea Singleton Class
public class DisplayArea {

    // Singleton Instance
    private static DisplayArea instance = null;
    private GamePanel gamePanel;

    // Display properties
    private JFrame displayArea;

    // Tile Sizing
    private final int tileSize = 16;        // 16 x 16px Tiles
    private final int scale = 3;            // 48 x 48px Tiles
    private final int scaledTileSize = tileSize * scale;

    // Screen dimensions (in tiles)
    private final double screenWidthInTiles;
    private final double screenHeightInTiles;

    /* Private constructor to initialize screen size and calculate
    tile layout */
    private DisplayArea() {
        double screenWidth =
                Toolkit.getDefaultToolkit().getScreenSize().getWidth();
        double screenHeight =
                Toolkit.getDefaultToolkit().getScreenSize().getHeight();
        screenWidthInTiles = screenWidth / scaledTileSize;
        screenHeightInTiles = screenHeight / scaledTileSize;
    }

    /* Public constructor that implements a singleton pattern to ensure
    the display class has only one instance */
    public static DisplayArea getInstance() {
        if(instance == null) {
            instance = new DisplayArea();
            instance.init();
        }
        return instance;
    }

    /* The init() method to be the setup entry point. */
    public void init() {
        // prevents reinitialization of a window
        if (displayArea != null)
            return;

        // Creating the window
        displayArea = new JFrame("Showcase Project");
        displayArea.setSize(Toolkit.getDefaultToolkit().getScreenSize());
        displayArea.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        displayArea.setResizable(true);
        displayArea.setLocationRelativeTo(null);


        // Creating the game panel
        gamePanel = new GamePanel(this, new Entity.Player());
        displayArea.add(gamePanel);
        displayArea.setVisible(true);

        // Start the game loop
        new GameLoop(gamePanel);
    }


    /* Getter methods */
    public double getScreenWidthInTiles() {
        return screenWidthInTiles;
    }
    public double getScreenHeightInTiles() {
        return screenHeightInTiles;
    }
    public int getTileSizeScaled() {
        return scaledTileSize;
    }




}
