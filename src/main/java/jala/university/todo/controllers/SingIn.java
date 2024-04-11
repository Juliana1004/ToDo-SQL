package jala.university.todo.controllers;

import jala.university.todo.Main;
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
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import static jala.university.todo.Main.changeScene;

public class SingIn {
    private static Connection connection;
    @FXML
    private TextField passwordTextField, emailTextField;
    @FXML
    private Label signingMessage;

    public void signUp(ActionEvent e) throws IOException {
        changeScene("/views/SignUp.fxml", "Sign Up", e);
    }

    public void onSignInButtonClick(ActionEvent actionEvent) throws SQLException, IOException {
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
        signingMessage.setText(mensaje);
        if (mensaje.equals("Bienvenido")) {
            intoApp(actionEvent);
        }

//        SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").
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
    }

    public static void intoApp(ActionEvent event) throws IOException {
        changeScene("/views/Dashboard.fxml", "Dashboard", event);
    }
}
