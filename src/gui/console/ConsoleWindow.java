package gui.console;

import gui.Window;

public class ConsoleWindow implements Window{
    private final String title;

    public ConsoleWindow(String title) {
        this.title = title;
    }

    @Override
    public void show() {
        System.out.println("[ConsoleWindow] Showing window:" + title);
    }
}
