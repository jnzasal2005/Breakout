
package breakout.controller;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import breakout.view.ModelView;


public class GameInputManager implements KeyListener {

    private GameModelManager gameModelManager;
    private boolean pKeyDown;

    // constructor
    public GameInputManager(GameModelManager gameModelManager, ModelView modelView) {

        this.gameModelManager = gameModelManager;
        this.pKeyDown = false;
        modelView.addKeyListener(this);
        modelView.setFocusable(true);
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            gameModelManager.setLeftPressed(true);
        }

        else if (key == KeyEvent.VK_RIGHT) {
            gameModelManager.setRightPressed(true);
        }

        else if (key == KeyEvent.VK_SPACE) {
            gameModelManager.startGame();
        }

        else if (key == KeyEvent.VK_P && !pKeyDown) {
            pKeyDown = true;
            gameModelManager.togglePause();
        }

        else if (key == KeyEvent.VK_R) {
            gameModelManager.resetGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            gameModelManager.setLeftPressed(false);
        }

        else if (key == KeyEvent.VK_RIGHT) {
            gameModelManager.setRightPressed(false);
        }

        else if (key == KeyEvent.VK_P) {
            pKeyDown = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
