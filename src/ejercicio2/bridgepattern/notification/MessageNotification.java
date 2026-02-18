package ejercicio2.bridgepattern.notification;

import ejercicio2.bridgepattern.visualizer.IVisualizer;

public class MessageNotification extends Notification{

    public MessageNotification(IVisualizer visualizer) {
        super(visualizer);
    }

    @Override
    public void display(String notification) {
        visualizer.printNotification("MessageNotification:  "+notification);
    }
}
