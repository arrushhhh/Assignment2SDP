package gui.console;

import gui.Button;
import gui.GUIFactory;
import gui.Window;

public class ConsoleFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new ConsoleButton("Confirm Delivery");
    }

    @Override
    public Window createWindow() {
        return new ConsoleWindow("Logistics Dashboard");
    }

}
