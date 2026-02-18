package ejercicio2.bridgepattern.visualizer;

public class MovilVisualizer implements IVisualizer{

    @Override
    public void printNotification(String notification) {
        System.out.println("The notification from Movil: "+notification);
    }
}
