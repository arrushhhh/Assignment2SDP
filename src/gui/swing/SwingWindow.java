package gui.swing;

import gui.Window;

public class SwingWindow implements Window {
    private final String title;
    public SwingWindow(String title) {
        this.title = title;
    }
    @Override
    public void show() {
        System.out.println("[SwingWindow] Showing Swing window: " + title);
    }
}