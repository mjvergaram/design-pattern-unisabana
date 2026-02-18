package ejercicio2.bridgepattern.notification;


import ejercicio2.bridgepattern.visualizer.IVisualizer;

public class AlertNotification extends Notification{

    public AlertNotification(IVisualizer visualizer) {
        super(visualizer);
    }

    @Override
    public void display(String notification) {
        visualizer.printNotification("AlertNotification:  "+notification);
    }
}
