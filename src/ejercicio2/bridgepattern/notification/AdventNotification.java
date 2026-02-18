package ejercicio2.bridgepattern.notification;


import ejercicio2.bridgepattern.visualizer.IVisualizer;

public class AdventNotification extends Notification{

    public AdventNotification(IVisualizer visualizer) {
        super(visualizer);
    }

    @Override
    public void display(String notification) {
        visualizer.printNotification("AdventNotification:  "+notification);
    }
}
