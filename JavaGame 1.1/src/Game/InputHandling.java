package Game;
/******************************************************************************
 * Handles all keyboard input
 ******************************************************************************/
import javax.swing.*;
import java.awt.event.*;
import Entity.Player;



public class InputHandling {

    Action leftAction;
    Action rightAction;
    Action upAction;
    Action downAction;

    public InputHandling(JComponent component, Player player) {
        InputMap inputMap = component.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = component.getActionMap();

        /* inputMap.put(KeyStroke.getKeyStroke("SHIFT"), "sprint");
        actionMap.put("sprint", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.getSprint();
                component.repaint();
            }
        });
         */

        //Bind UP
        inputMap.put(KeyStroke.getKeyStroke("W"), "moveUp");
        actionMap.put("moveUp", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.setMovingUp(true);
                component.repaint();
                System.out.println("Player moved up");
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("released W"), "stopUp");
        actionMap.put("stopUp", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.setMovingUp(false);
                component.repaint();
                System.out.println("Player stopped up");
            }
        });

        // Bind LEFT
        inputMap.put(KeyStroke.getKeyStroke("A"), "moveLeft");
        actionMap.put("moveLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.setMovingLeft( true);
                component.repaint();
                System.out.println("Player moved left");
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("released A"), "stopLeft");
        actionMap.put("stopLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.setMovingLeft(false);
                component.repaint();
                System.out.println("Player stopped left");
            }
        });

        // Bind DOWN
        inputMap.put(KeyStroke.getKeyStroke("S"), "moveDown");
        actionMap.put("moveDown", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.setMovingDown(true);
                component.repaint();
                System.out.println("Player moved down");
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("released S"), "stopDown");
        actionMap.put("stopDown", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.setMovingDown(false);
                component.repaint();
                System.out.println("Player stopped down");
            }
        });

        // Bind RIGHT
        inputMap.put(KeyStroke.getKeyStroke("D"), "moveRight");
        actionMap.put("moveRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.setMovingRight(true);
                component.repaint();
                System.out.println("Player moved right");
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("released D"), "stopRight");
        actionMap.put("stopRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player.setMovingRight(false);
                component.repaint();
                System.out.println("Player stopped right");
            }
        });
    }
}