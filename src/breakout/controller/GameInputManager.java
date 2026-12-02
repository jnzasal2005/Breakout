
package breakout.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import breakout.view.ModelView;


public class GameInputManager implements KeyListener {

    // attributes
    private GameModelManager gameModelManager;
    private ModelView modelView;


    // constructor
    public GameInputManager(GameModelManager gameModelManager, ModelView modelView) {

        this.gameModelManager = gameModelManager;
        this.modelView = modelView;

        modelView.addKeyListener(this);
        modelView.setFocusable(true);
    }


    // handle key press
    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            gameModelManager.movePaddleLeft();
        }

        else if (key == KeyEvent.VK_RIGHT) {
            gameModelManager.movePaddleRight();
        }

        else if (key == KeyEvent.VK_SPACE) {
            gameModelManager.startGame();
        }

        else if (key == KeyEvent.VK_P) {
            gameModelManager.pauseGame();
        }

        else if (key == KeyEvent.VK_R) {
            gameModelManager.resetGame();
        }
    }


    @Override
    public void keyReleased(KeyEvent e) {
    }


    @Override
    public void keyTyped(KeyEvent e) {
    }
}
