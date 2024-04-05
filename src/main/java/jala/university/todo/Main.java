package jala.university.todo;

import jala.university.todo.Dbconnection.MySQLConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage Stage) {

        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/Session.fxml"));
            Scene scene = new Scene(root,825,525);
            Stage.setScene(scene);
            Stage.setResizable(false);
            Stage.show();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        MySQLConnection database = new MySQLConnection();
        database.getConnection("to_do");
        launch(args);
    }

}
