
package breakout.launch;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Dimension;

import breakout.model.GameModel;
import breakout.view.ModelView;
import breakout.controller.ModelViewManager;
import breakout.controller.GameModelManager;
import breakout.controller.GameInputManager;


public class Breakout {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            //create the model
            GameModel gameModel = new GameModel();

            //create the view
            ModelView modelView = new ModelView(gameModel);
            modelView.setPreferredSize(new Dimension(800, 600));

            // create the view manager
            ModelViewManager modelViewManager =
                new ModelViewManager(modelView);

            // create the game model manager
            GameModelManager gameModelManager =
                new GameModelManager(gameModel, modelViewManager);

            // create the input manager
            GameInputManager gameInputManager =
                new GameInputManager(gameModelManager, modelView);

            // create the window
            JFrame frame = new JFrame("Breakout");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(modelView);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);

            // request keyboard focus
            modelView.requestFocusInWindow();

            //draw the initial game
            modelViewManager.redraw();
        });
    }
}
