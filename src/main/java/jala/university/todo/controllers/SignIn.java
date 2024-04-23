package jala.university.todo.controllers;

import jala.university.todo.Main;
import jala.university.todo.utils.MessageUpdater;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.concurrent.TimeUnit;

import static jala.university.todo.Main.changeScene;

public class SignIn {
    private static final int MAX_LOGIN_ATTEMPTS = 4;
    private static final long LOCKOUT_DURATION = TimeUnit.HOURS.toMillis(2);
    public static String idUser;
    private static Connection connection;
    private int loginAttempts = 0;
    private long lastLoginAttemptTime = 0;
    // Declaración de elementos de la interfaz de usuario utilizando la anotación @FXML
    @FXML
    private TextField passwordTextField, emailTextField;
    @FXML
    private Text txtMessage;

    // Método para cambiar a la vista de registro (SignUp.fxml)
    public void signUp(ActionEvent e) throws IOException {
        changeScene("/views/SignUp.fxml", "Sign Up", e);
    }

    // Método para manejar el evento de clic en el botón de inicio de sesión
    public void onSignInButtonClick(ActionEvent actionEvent) throws SQLException, IOException {
        connection = Main.getConnection();
        String email = emailTextField.getText();
        String password = passwordTextField.getText();

        // Verificar si el usuario está bloqueado temporalmente debido a intentos fallidos anteriores
        if (isUserLockedOut()) {
            txtMessage.setText("Su cuenta está bloqueada temporalmente. Intente nuevamente en 2 horas.");
            return;
        }
        idUser = email;

        // Verificar las credenciales del usuario llamando al procedimiento almacenado 'login'
        String sql = "{CALL login(?, ?, ?)}";
        CallableStatement stmt = connection.prepareCall(sql);
        stmt.setString(1, email);
        stmt.setString(2, password);
        stmt.registerOutParameter(3, Types.VARCHAR);
        stmt.executeUpdate();
        String mensaje = stmt.getString(3);

        // Manejar el resultado de la autenticación
        if (mensaje.equals("Bienvenido")) {
            intoApp(actionEvent);
            resetLoginAttempts();
        } else {
            txtMessage.setText("Invalid credentials");
            MessageUpdater messageUpdater = new MessageUpdater();
            messageUpdater.setTimeline(txtMessage);
            recordFailedLoginAttempt(); // Registrar el intento de inicio de sesión fallido
        }
    }

    private void intoApp(ActionEvent event) throws IOException {
        changeScene("/views/Dashboard.fxml", "Dashboard", event);
    }

    private boolean isUserLockedOut() {
        long currentTime = System.currentTimeMillis();
        return loginAttempts >= MAX_LOGIN_ATTEMPTS && (currentTime - lastLoginAttemptTime) < LOCKOUT_DURATION;
    }

    private void recordFailedLoginAttempt() {
        long currentTime = System.currentTimeMillis();
        if ((currentTime - lastLoginAttemptTime) > LOCKOUT_DURATION) {
            // Reiniciar el contador de intentos si ha pasado más de LOCKOUT_DURATION desde el último intento fallido
            resetLoginAttempts();
        }
        loginAttempts++;
        lastLoginAttemptTime = currentTime;
    }

    private void resetLoginAttempts() {
        loginAttempts = 0;
        lastLoginAttemptTime = 0;
    }
}