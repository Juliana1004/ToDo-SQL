package jala.university.todo.controllers;

import jala.university.todo.tables.Users;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import static jala.university.todo.Main.changeScene;

public class Dashboard {
    private static Connection connection;
    @FXML
    private TextField passwordTextField, emailTextField;
    @FXML
    private Label signingMessage;

    public void exitSession(ActionEvent e) throws IOException {
        changeScene("/views/SignIn.fxml", "Exit", e);
    }

    public void addTask(ActionEvent e) throws IOException {
        changeScene("/views/Task.fxml", "Add task", e);
    }

}
