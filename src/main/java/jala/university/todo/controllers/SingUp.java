package jala.university.todo.controllers;

import jala.university.todo.Main;
import jala.university.todo.utils.MessageUpdater;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import static jala.university.todo.Main.changeScene;

public class SingUp {

    private static final Connection connection = Main.getConnection();
    int valid = 0;
    @FXML
    private TextField nameTextField, emailTextField, lastNameTextField;
    @FXML
    private PasswordField passwordTextField;
    @FXML
    private Text txtMessage;

    public void signIn(ActionEvent e) throws IOException {
        changeScene("/views/SignIn.fxml", "Sign In", e);
    }

    public void register() throws SQLException {
        if (connection == null) {
            System.out.println("La conexión es nula. Verifica la inicialización.");
            return;
        }
        boolean userValid = valid <= 4;
        String name = nameTextField.getText();
        String lastName = lastNameTextField.getText();
        String email = emailTextField.getText();
        String password = passwordTextField.getText();
        // Insertar datos en la base de datos
        try {
            String sql = "{CALL register(?, ?, ?, ?, ?, ?)}";
            CallableStatement stmt = connection.prepareCall(sql);
            stmt.setString(1, email);
            stmt.setString(2, name);
            stmt.setString(3, lastName);
            stmt.setString(4, password);
            stmt.setBoolean(5, userValid);
            stmt.registerOutParameter(6, Types.VARCHAR);
            stmt.executeUpdate();
            String mensaje = stmt.getString(6);
            Platform.runLater(() -> {
                txtMessage.setText(mensaje);
                MessageUpdater messageUpdater = new MessageUpdater();
                messageUpdater.setTimeline(txtMessage);
            });
        } catch (Exception e) {
            System.out.println("Error y revisar");
            e.printStackTrace();
        }
    }
    @FXML
    private void onSignUpButtonClick() throws SQLException {
        if (nameTextField.getText().isEmpty() || lastNameTextField.getText().isEmpty() ||
                emailTextField.getText().isEmpty() || passwordTextField.getOpaqueInsets() == null) {
            txtMessage.setText("Please fill all the fields");
            MessageUpdater messageUpdater = new MessageUpdater();
            messageUpdater.setTimeline(txtMessage);
        } else {
            register();
        }
    }
}

