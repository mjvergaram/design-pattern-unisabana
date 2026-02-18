package ejercicio2.bridgepattern.notification;


import ejercicio2.bridgepattern.visualizer.IVisualizer;

public class ConfirmationNotification extends Notification{

    public ConfirmationNotification(IVisualizer visualizer) {
        super(visualizer);
    }

    @Override
    public void display(String notification) {
        visualizer.printNotification("ConfirmationNotification:  "+notification);
    }
}
