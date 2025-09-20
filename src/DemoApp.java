import gui.Button;
import gui.Window;
import gui.GUIFactory;
import gui.console.ConsoleFactory;
import gui.swing.SwingFactory;

public class DemoApp {
    public static void main(String[] args) {
        System.out.println("=== Factory Method demo ===");

        Logistics road = new RoadLogistics();
        Logistics sea = new SeaLogistics();

        road.planDelivery();
        sea.planDelivery();

        System.out.println("\n=== Abstract Factory (GUI) demo ===");

        GUIFactory consoleFactory = new ConsoleFactory();
        GUIFactory swingFactory = new SwingFactory();

        useFactory(consoleFactory);

        useFactory(swingFactory);
    }

    private static void useFactory(GUIFactory factory) {
        Window window = factory.createWindow();
        Button button = factory.createButton();

        window.show();
        button.render();

        System.out.println("-- Components created by: " +
                factory.getClass().getSimpleName());
    }
}


