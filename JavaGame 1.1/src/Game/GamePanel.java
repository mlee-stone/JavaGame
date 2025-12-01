/******************************************************************************
 * Core game rendering and links to the game area, and display area

 ******************************************************************************/
package Game;
import Entity.Player;

import javax.swing.*;
import java.awt.*;


public class GamePanel extends JPanel {
    private DisplayArea display;
    private Player player;
    private InputHandling keyBinding;

    public GamePanel(DisplayArea display, Player player) {
        this.display = display;
        this.player = player;

        this.keyBinding = new InputHandling(this, this.player);
        setFocusable(true);

        requestFocusInWindow();

    }

    public void update() {
        player.update();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        player.draw(g2d);

        g2d.dispose();
    }

    public Player getPlayer() {
        return player;
    }
}
