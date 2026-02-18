package ejercicio2.bridgepattern.visualizer;

public class DesktopVisualizer implements IVisualizer{

    @Override
    public void printNotification(String notification) {
        System.out.println("The notification from Desktop: "+notification);
    }
}
