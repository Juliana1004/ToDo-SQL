package jala.university.todo.controllers;

import jala.university.todo.tables.Task;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.hibernate.mapping.Map;
import org.hibernate.mapping.Property;
import org.hibernate.mapping.Table;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import static jala.university.todo.Main.changeScene;
import static jala.university.todo.Main.getConnection;

public class Dashboard implements Initializable{
    private static Connection connection = getConnection();
    @FXML
    private TableColumn<Task,String> idC;
    @FXML
    private TableColumn<Task,String> lastNameC;
    @FXML
    private TableColumn<Task,String> languageC;
    @FXML
    private TableColumn<Task,String> hourlyRateC;
    @FXML
    private TableView<Task> searchTable;
    ObservableList<Task> tasksObservableList = FXCollections.observableArrayList();

    public void exitSession(ActionEvent e) throws IOException {
        changeScene("/views/SignIn.fxml", "Exit", e);
    }
    public void addTask(ActionEvent e) throws IOException {
        changeScene("/views/Task.fxml", "Add task", e);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            PreparedStatement statement = connection.prepareStatement("SELECT nameT,descripcion,expiration_date,creation_date FROM task");
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String nameT = resultSet.getString("nameT");
                String description = resultSet.getString("descripcion");
                String expiration_date = resultSet.getString("expiration_date");
                String creation_date = resultSet.getString("creation_date");
                //Populate table
                tasksObservableList.add(new Task(nameT, description, expiration_date, creation_date));
            }
            idC.setCellValueFactory(new PropertyValueFactory<>("nameT"));
            lastNameC.setCellValueFactory(new PropertyValueFactory<>("description"));
            languageC.setCellValueFactory(new PropertyValueFactory<>("creation_date"));
            hourlyRateC.setCellValueFactory(new PropertyValueFactory<>("expiration_date"));
            searchTable.setItems(tasksObservableList);
        } catch (SQLException ex) {
            Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            System.out.println("Fallo en la base de datos-Tabla tasks");
        }
    }
}
