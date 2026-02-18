package ejercicio2.bridgepattern.notification;


import ejercicio2.bridgepattern.visualizer.IVisualizer;

public abstract class Notification {

    protected IVisualizer visualizer;

    public Notification(IVisualizer visualizer){
        this.visualizer = visualizer;
    }

    public abstract void display(String notification);
}
