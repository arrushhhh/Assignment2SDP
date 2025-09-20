package gui.swing;

import gui.Button;
import gui.GUIFactory;
import gui.Window;

public class SwingFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new SwingButton("Dispatch");
    }
    @Override
    public Window createWindow() {
        return new SwingWindow("Dispatcher UI");
    }
}