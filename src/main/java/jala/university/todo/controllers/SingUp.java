package jala.university.todo.controllers;

import jala.university.todo.Main;
import jala.university.todo.utils.MessageUpdater;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.regex.Pattern;

import static jala.university.todo.Main.changeScene;

public class SingUp {

    private static Connection connection = Main.getConnection();
    @FXML
    private TextField nameTextField, emailTextField, lastNameTextField;
    @FXML
    private PasswordField passwordTextField, passwordConfirmTextField;
    @FXML
    private Text txtMessage;

    public void signIn(ActionEvent e) throws IOException {
        changeScene("/views/SignIn.fxml", "Sign In", e);
    }

    public void onSignUpButtonClick() throws SQLException {
        // Verificar si los campos están vacíos
        if (nameTextField.getText().isEmpty() || lastNameTextField.getText().isEmpty() ||
                emailTextField.getText().isEmpty() || passwordTextField.getText().isEmpty() ||
                passwordConfirmTextField.getText().isEmpty())
        {
            txtMessage.setText("Error Todos los campos son obligatorios.");
            return;
        }

        // Resto del código para el registro del usuario
        connection = Main.getConnection();
        String name = nameTextField.getText();
        String lastName = lastNameTextField.getText();
        String email = emailTextField.getText();
        String password = passwordTextField.getText();
        String confirmPassword = passwordConfirmTextField.getText();
        String mensaje = "Usuario ingresado con exito";

        // Validar que el nombre y apellido no contengan números
        if (!isValidName(name)) {
            clear();
            txtMessage.setText("Error El nombre no debe contener números.");
            return;
        }
        if (!isValidName(lastName)) {
            clear();
            txtMessage.setText("Error El apellido no debe contener números.");
            MessageUpdater messageUpdater = new MessageUpdater();
            messageUpdater.setTimeline(txtMessage);
            return;
        }
        // Validar el formato del correo electrónico
        if (!isValidEmail(email)) {
            clear();
            txtMessage.setText("Error Formato de correo electrónico inválido. Por favor, utilice una dirección de correo electrónico válida.");
            MessageUpdater messageUpdater = new MessageUpdater();
            messageUpdater.setTimeline(txtMessage);
            return;
        }
        if(!confirmPassword.equals(password)) {
            clear();
            txtMessage.setText("Las contraseñas no coinciden. Por favor, inténtelo de nuevo.");
            MessageUpdater messageUpdater = new MessageUpdater();
            messageUpdater.setTimeline(txtMessage);
            return;
        }


        // Insertar datos en la base de datos
        try {
            String sql = "{CALL register(?, ?, ?, ?, ?, ?)}";
            CallableStatement stmt = connection.prepareCall(sql);
            stmt.setString(1, email);
            stmt.setString(2, name);
            stmt.setString(3, lastName);
            stmt.setString(4, password);
            stmt.setBoolean(5, true); // Parámetro de salida
            stmt.setString(6, mensaje);
            stmt.executeUpdate();
            // Mostrar mensaje de éxito
            txtMessage.setText("Éxito Usuario registrado correctamente.");
            MessageUpdater messageUpdater = new MessageUpdater();
            messageUpdater.setTimeline(txtMessage);
            // Limpiar los campos después del registro exitoso
            clear();

        } catch (Exception e) {
            txtMessage.setText("Credenciales inválidas. Por favor, inténtelo de nuevo.");
            MessageUpdater messageUpdater = new MessageUpdater();
            messageUpdater.setTimeline(txtMessage);
            e.printStackTrace();
            clear();
        }
    }

    // Método para validar el formato del correo electrónico
    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&-]+(?:\\.[a-zA-Z0-9_+&-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return Pattern.compile(emailRegex).matcher(email).matches();
    }

    public void clear(){
        nameTextField.clear();
        lastNameTextField.clear();
        emailTextField.clear();
        passwordTextField.clear();
        passwordConfirmTextField.clear();
    }

    // Método para validar que el nombre y apellido no contengan números
    private boolean isValidName(String name) {
        return !name.matches(".\\d.");
    }
}