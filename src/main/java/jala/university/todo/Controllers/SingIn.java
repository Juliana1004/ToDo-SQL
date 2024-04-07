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

public class SingIn {
    private static Connection connection;
    @FXML
    private TextField passwordTextField;
    @FXML
    private TextField emailTextField;

    public void signUp(ActionEvent e) throws IOException {
        changeScene("/views/SignUp.fxml", "Sign Up", e);
    }

    public void onSignInButtonClick() throws SQLException {
        connection = Main.getConnection();
        String email = emailTextField.getText();
        String password = passwordTextField.getText();

        String sql = "{CALL login(?, ?, ?)}";
        CallableStatement stmt = connection.prepareCall(sql);
        stmt.setString(1, email);
        stmt.setString(2, password);
        stmt.registerOutParameter(3, Types.VARCHAR);
        stmt.executeUpdate();
        String mensaje = stmt.getString(3);
        System.out.println("Mensaje: " + mensaje);
    }
}
