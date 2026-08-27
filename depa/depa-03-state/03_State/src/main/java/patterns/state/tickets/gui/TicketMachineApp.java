package patterns.state.tickets.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import patterns.state.tickets.TicketMachine;
import patterns.state.tickets.TicketMachine1;

public class TicketMachineApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        TicketMachine m = new TicketMachine1();
        Scene scene = new Scene(new TicketMachineGui(m));
        primaryStage.setTitle("VBZ Ticketmachine");
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setHeight(4 * 174);
        primaryStage.setWidth(4 * 141);
        primaryStage.setResizable(false);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
