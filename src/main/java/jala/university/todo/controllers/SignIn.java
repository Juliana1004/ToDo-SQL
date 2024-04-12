package jala.university.todo.controllers;

import jala.university.todo.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.concurrent.TimeUnit;

import static jala.university.todo.Main.changeScene;

public class SignIn {
    // Declaración de variables estáticas para la conexión y el control de intentos de inicio de sesión
    private static Connection connection;
    private int loginAttempts = 0;
    private long lastLoginAttemptTime = 0;
    private static final int MAX_LOGIN_ATTEMPTS = 4;
    private static final long LOCKOUT_DURATION = TimeUnit.HOURS.toMillis(2);

    // Declaración de elementos de la interfaz de usuario utilizando la anotación @FXML
    @FXML
    private TextField passwordTextField, emailTextField;
    @FXML
    private Label signingMessage;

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
            signingMessage.setText("Su cuenta está bloqueada temporalmente. Intente nuevamente en 2 horas.");
            return;
        }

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
            intoApp(actionEvent); // Cambiar a la vista del panel de control
            resetLoginAttempts(); // Restablecer el contador de intentos de inicio de sesión
        } else {
            signingMessage.setText("Credenciales inválidas. Por favor, inténtelo de nuevo.");
            recordFailedLoginAttempt(); // Registrar el intento de inicio de sesión fallido
        }
    }

    // Método para cambiar a la vista del panel de control (Dashboard.fxml)
    private void intoApp(ActionEvent event) throws IOException {
        changeScene("/views/Dashboard.fxml", "Dashboard", event);
    }

    // Método para verificar si el usuario está bloqueado temporalmente
    private boolean isUserLockedOut() {
        long currentTime = System.currentTimeMillis();
        return loginAttempts >= 3MAX_LOGIN_ATTEMPTS && (currentTime - lastLoginAttemptTime) < LOCKOUT_DURATION;
    }

    // Método para registrar un intento fallido de inicio de sesión
    private void recordFailedLoginAttempt() {
        long currentTime = System.currentTimeMillis();
        if ((currentTime - lastLoginAttemptTime) > LOCKOUT_DURATION) {
            // Reiniciar el contador de intentos si ha pasado más de LOCKOUT_DURATION desde el último intento fallido
            resetLoginAttempts();
        }
        loginAttempts++;
        lastLoginAttemptTime = currentTime;
    }

    // Método para restablecer el contador de intentos de inicio de sesión
    private void resetLoginAttempts() {
        loginAttempts = 0;
        lastLoginAttemptTime = 0;
    }
}








// SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").
//                addAnnotatedClass(Users.class).buildSessionFactory();
//        Session session = sessionFactory.openSession();
//
//        try {
//            session.beginTransaction();
//            Query<Users> query = session.createQuery("FROM Users WHERE email = :emailInput AND password = :passwordInput", Users.class);
//            query.setParameter("emailInput", emailTextField.getText());
//            query.setParameter("passwordInput", passwordTextField.getText());
//
//            Users user = query.uniqueResult();
//
//            if (user != null) {
//                changeScene("/views/Dashboard.fxml", "Dashboard", actionEvent);
//            } else {
//                signingMessage.setText("User not registered");
//            }
//
//            session.getTransaction().commit();
//            session.close();
//
//        } catch (Exception e){
//            e.getMessage();
//        }