package jala.university.todo.Controllers;

import jala.university.todo.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import static jala.university.todo.Main.changeScene;

public class SingUp {
    private static Connection connection;
    int valid = 0;
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField emailTextField;
    @FXML
    private TextField lastNameTextField;
    @FXML
    private TextField passwordTextField;

    public void signIn(ActionEvent e) throws IOException, SQLException {
        changeScene("/views/SignIn.fxml", "Sign In", e);
    }

    public void onSignUpButtonClick() throws SQLException {
        boolean userValid = valid <= 4;
        connection = Main.getConnection();
        String name = nameTextField.getText();
        String lastName = lastNameTextField.getText();
        String email = emailTextField.getText();
        String password = passwordTextField.getText();
        // Insertar datos en la base de datos

        String sql = "{CALL register(?, ?, ?, ?, ?, ?)}";
        CallableStatement stmt = connection.prepareCall(sql);
        stmt.setString(1, email);
        stmt.setString(2, name);
        stmt.setString(3, lastName);
        stmt.setString(4, password);
        stmt.setBoolean(5, userValid);
        stmt.registerOutParameter(6, Types.VARCHAR); // Parámetro de salida
        stmt.executeUpdate();

        String mensaje = stmt.getString(6); // Traer el de salida después de la ejecución

        System.out.println("Mensaje: " + mensaje);
    }
}
