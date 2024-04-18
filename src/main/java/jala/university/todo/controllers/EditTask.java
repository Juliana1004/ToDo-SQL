package jala.university.todo.controllers;

import jala.university.todo.Main;
import jala.university.todo.tables.Task;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

import static jala.university.todo.Main.changeScene;

public class EditTask {

    private static final Connection connection = Main.getConnection();
    Task task = Task.getInstance();

    @FXML
    private TextField title;
    @FXML
    private TextArea description;
    @FXML
    private DatePicker deadline;
    @FXML
    private ComboBox<String> categoriesComboBox;

    @FXML
    public void returnPage(ActionEvent e) throws IOException {
        changeScene("/views/Dashboard.fxml", "Return Dashboard", e);
    }

    public void initialize() {
        try {
            ObservableList<String> categoriesList = FXCollections.observableArrayList();
            PreparedStatement stmt = connection.prepareStatement("SELECT nameC FROM category");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String category = rs.getString("nameC");
                categoriesList.add(category);
            }

            // Establecer la lista de elementos en el ComboBox
            categoriesComboBox.setItems(categoriesList);

            //Llamar los valores de la tarea seleccionada
            title.setText(task.getNameT());
            description.setText(task.getDescription());
            if (task.getExpiration_date() != null) {
                deadline.setValue(LocalDate.parse(task.getExpiration_date()));
            }
            categoriesComboBox.setValue(task.getCategory());

            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void modifyTask() {
        int id = task.getId();
        String fieldTitle = title.getText();
        String fieldDescription = description.getText();
        String fieldDeadline = "";

        if (deadline.getValue() != null) {
            fieldDeadline = deadline.getValue().toString();
        }

        try {
            String query = "UPDATE task SET nameT = ?, descripcion = ?, expiration_date = ? WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, fieldTitle);
            statement.setString(2, fieldDescription);
            statement.setString(3, fieldDeadline);
            statement.setInt(4, id);
            statement.executeUpdate();
            statement.close();
            System.out.println("Data updated");

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

