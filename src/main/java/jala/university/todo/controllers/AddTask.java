package jala.university.todo.controllers;

import jala.university.todo.Main;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.sql.*;

import static jala.university.todo.Main.changeScene;

public class AddTask {
    private static final Connection connection = Main.getConnection();
    @FXML
    private TextField Description;
    @FXML
    private TextArea DetailsArea;
    @FXML
    private DatePicker Deadline;
    @FXML
    private ComboBox<String> categoriesComboBox;


    @FXML
    private void onAddTaskButtonClick() throws SQLException {
        if (DetailsArea.getText().isEmpty() || Deadline.getValue() == null) {
            System.out.println("Error");
        } else {
            addTaskDataBase();
        }
    }

    @FXML
    public void initialize() throws SQLException {
        // Crear una lista observable de elementos para el ComboBox
        ObservableList<String> categoriesList = FXCollections.observableArrayList();
        PreparedStatement stmt = connection.prepareStatement("SELECT nameC FROM category");
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            String category = rs.getString("nameC");
            categoriesList.add(category);
        }

        // Establecer la lista de elementos en el ComboBox
        categoriesComboBox.setItems(categoriesList);
    }

    public void addTaskDataBase() throws SQLException {
        String name = DetailsArea.getText();
        if (Description.getText().isEmpty()) {
            Description.setText(" ");
        }
        String description = Description.getText();
        String deadline = Deadline.getValue().toString();
        String category = categoriesComboBox.getSelectionModel().getSelectedItem();
        String status = "Pendiente";
        PreparedStatement stmt1 = connection.prepareStatement("SELECT id FROM category WHERE nameC = ?");
        stmt1.setString(1, category);
        ResultSet rs1 = stmt1.executeQuery();
        int categoryId;
        if (rs1.next()) {
            categoryId = rs1.getInt("id");
        } else {
            categoryId = 0;
        }
        String sql = "{CALL add_task(?,?,?,?,?,?)}";
        CallableStatement stmt = connection.prepareCall(sql);
        stmt.setString(1, status);
        stmt.setString(2, String.valueOf(categoryId));
        stmt.setString(3, description);
        stmt.setString(4, name);
        stmt.setString(5, deadline);
        stmt.setString(6, SignIn.idUser);
        stmt.executeUpdate();
    }

    @FXML
    private void returnPage(ActionEvent e) throws IOException {
        changeScene("/views/Dashboard.fxml", "Return Dashboard", e);
    }

}

