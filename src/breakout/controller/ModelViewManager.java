package breakout.controller;

import breakout.view.ModelView;


public class ModelViewManager {

    // attributes
    private ModelView modelView;


    // constructor
    public ModelViewManager(ModelView modelView) {
        this.modelView = modelView;
    }


    // redraw the game
    public void redraw() {
        modelView.removeAll();
        modelView.drawGame();
    }
}