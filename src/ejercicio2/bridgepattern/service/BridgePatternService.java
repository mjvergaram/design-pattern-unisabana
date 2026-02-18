package ejercicio2.bridgepattern.service;


import ejercicio2.bridgepattern.notification.*;
import ejercicio2.bridgepattern.visualizer.DesktopVisualizer;
import ejercicio2.bridgepattern.visualizer.IVisualizer;
import ejercicio2.bridgepattern.visualizer.MovilVisualizer;
import ejercicio2.bridgepattern.visualizer.WebVisualizer;

public class BridgePatternService {

    public static void createAndExecuteTest() {
        System.out.println("******   Start Bridge Pattern    ******\n");

        System.out.println("******   Movil    ******");
        IVisualizer   movilVisualizer               = new MovilVisualizer();
        Notification messageNotification            = new MessageNotification(movilVisualizer);
        Notification  alertNotificationMovil        = new AlertNotification(movilVisualizer);
        Notification  adventNotificationMovil       = new AdventNotification(movilVisualizer);
        Notification  confirmationNotificarionMovil = new ConfirmationNotification(movilVisualizer);

        messageNotification.display("Hello via movil");
        alertNotificationMovil.display("Mobile: connected");
        adventNotificationMovil.display("Caution: Mobile access");
        confirmationNotificarionMovil.display("Mobile: Sync complete");

        System.out.println("\n*****   Desktop    ******");


        IVisualizer  desktopVisualizer                  = new DesktopVisualizer();
        Notification messageNotificationDesktop         = new MessageNotification(desktopVisualizer);
        Notification alertNotificationDesktop           = new AlertNotification(desktopVisualizer);
        Notification adventNotificationDesktop          = new AdventNotification(desktopVisualizer);
        Notification confirmationNotificationDesktop    = new ConfirmationNotification(desktopVisualizer);

        messageNotificationDesktop.display("Desktop: Status ok");
        alertNotificationDesktop.display("Desktop alert");
        adventNotificationDesktop.display("Warning via desktop");
        confirmationNotificationDesktop.display("Done via desktop");

        System.out.println("\n*****   Web        ******");

        IVisualizer webVisualizer                       = new WebVisualizer();
        Notification messageNotificationWeb             = new MessageNotification(webVisualizer);
        Notification alertNotificationWeb               = new AlertNotification(webVisualizer);
        Notification adventNotificationWeb              = new AdventNotification(webVisualizer);
        Notification confirmationNotificationWeb        = new ConfirmationNotification(webVisualizer);

        messageNotificationWeb.display("Web: Session active");
        alertNotificationWeb.display("Alert: web action");
        adventNotificationWeb.display("Warning via web");
        confirmationNotificationWeb.display("Web: transaction ok");

        System.out.println("\n******   End Bridge Pattern    ******\n");
    }
}
