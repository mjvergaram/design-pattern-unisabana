package ejercicio2.bridgepattern.visualizer;

public class WebVisualizer implements IVisualizer{

    @Override
    public void printNotification(String notification) {
        System.out.println("The notification from Web: "+notification);
    }
}
