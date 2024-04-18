package jala.university.todo.controllers;

import jala.university.todo.tables.Task;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import static jala.university.todo.Main.changeScene;
import static jala.university.todo.Main.getConnection;

public class ImportantTask implements Initializable {

    private static final Connection connection = getConnection();
    Task task = Task.getInstance();
    ObservableList<Task> tasksObservableList = FXCollections.observableArrayList();

    @FXML
    private TableColumn<Task,String> id, titleC, descriptionC, categoryC, statusC, creationC, deadC;
    @FXML
    private TableView<Task> searchTable;
    @FXML
    private TextField searchBar;


    public void addTask(ActionEvent e) throws IOException {
        changeScene("/views/Task.fxml", "Add task", e);
    }
    public void returnDashboard(ActionEvent e) throws IOException {
        changeScene("/views/Dashboard.fxml", "Return Dashboard", e);
    }
    @FXML
    public void exitSession(ActionEvent e) throws IOException {
        changeScene("/views/SignIn.fxml", "Exit", e);
    }

    @FXML
    private void editTask(ActionEvent e) throws IOException {
        changeScene("/views/EditTask.fxml", "Edit task", e);
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {String query = "SELECT t.id, t.nameT, t.descripcion, c.nameC AS category_name, t.statusT, t.expiration_date, t.creation_date " +
                "FROM task t " +
                "JOIN toDo td ON t.id = td.id_task " +
                "JOIN category c ON t.id_category = c.id " +
                "WHERE td.email = ? AND (c.nameC = 'Importante' OR t.expiration_date = now() AND c.nameC = 'Importante')";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, SignIn.idUser);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String nameT = resultSet.getString("nameT");
                String description = resultSet.getString("descripcion");
                String category = resultSet.getString("category_name");
                String status = resultSet.getString("statusT");
                String expiration_date = resultSet.getString("expiration_date");
                String creation_date = resultSet.getString("creation_date");
                //Populate table
                tasksObservableList.add(new Task(id,nameT, description, category, status, expiration_date, creation_date));
            }

            id.setCellValueFactory(new PropertyValueFactory<>("id"));
            titleC.setCellValueFactory(new PropertyValueFactory<>("nameT"));
            descriptionC.setCellValueFactory(new PropertyValueFactory<>("description"));
            categoryC.setCellValueFactory(new PropertyValueFactory<>("category"));
            statusC.setCellValueFactory(new PropertyValueFactory<>("status"));
            creationC.setCellValueFactory(new PropertyValueFactory<>("creation_date"));
            deadC.setCellValueFactory(new PropertyValueFactory<>("expiration_date"));
            searchTable.setItems(tasksObservableList);

            FilteredList<Task> filteredList = new FilteredList<>(tasksObservableList, b -> true);
            searchBar.textProperty().addListener((observable, oldValue, newValue) -> {
                filteredList.setPredicate(task -> {
                    if (newValue == null || newValue.trim().isEmpty()) {
                        return true; // Mostrar todos
                    }

                    String searchKeyword = newValue.trim().toLowerCase();

                    return task.getNameT().toLowerCase().contains(searchKeyword)
                            || task.getDescription().toLowerCase().contains(searchKeyword)
                            || task.getCategory().toLowerCase().contains(searchKeyword)
                            || task.getStatus().toLowerCase().contains(searchKeyword)
                            || task.getCreation_date().toLowerCase().contains(searchKeyword)
                            || task.getExpiration_date().toLowerCase().contains(searchKeyword);
                });
            });
            SortedList<Task> sortedList = new SortedList<>(filteredList);
            sortedList.comparatorProperty().bind(searchTable.comparatorProperty());
            searchTable.setItems(sortedList);
        } catch (SQLException ex) {
            Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            ex.printStackTrace();
            System.out.println("Fallo en la base de datos-Tabla tasks");
        }

        searchTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                Task selectedTask = searchTable.getSelectionModel().getSelectedItem();
                if (selectedTask != null) {
                    task.setId(selectedTask.getId());
                    task.setNameT(selectedTask.getNameT());
                    task.setDescription(selectedTask.getDescription());
                    task.setCategory(selectedTask.getCategory());
                    task.setExpiration_date(selectedTask.getExpiration_date());
                }
            }
        });
    }
}
