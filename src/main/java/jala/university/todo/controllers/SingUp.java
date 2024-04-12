package jala.university.todo.Controllers;

import jala.university.todo.Main;
import jala.university.todo.tables.Users;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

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
    private TextField nameTextField, emailTextField, lastNameTextField;
    @FXML
    private PasswordField passwordTextField;
    @FXML
    private Label signupMessage;

    public void signIn(ActionEvent e) throws IOException {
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
        try {
            String sql = "{CALL register(?, ?, ?, ?, ?, ?)}";
            CallableStatement stmt = connection.prepareCall(sql);
            stmt.setString(1, email);
            stmt.setString(2, name);
            stmt.setString(3, lastName);
            stmt.setString(4, password);
            stmt.setBoolean(5, userValid);
            stmt.registerOutParameter(6, Types.VARCHAR); // Parámetro de salida
            stmt.executeUpdate();
            String mensaje = stmt.getString(6);
            signupMessage.setText(mensaje);// Traer el de salida después de la ejecución
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Error y revisar");
        }


    }


//        SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").
//                addAnnotatedClass(Users.class).buildSessionFactory();
//        Session session = sessionFactory.openSession();
//
//            try {
//                Users user = new Users(emailTextField.getText(), nameTextField.getText(), lastNameTextField.getText(), passwordTextField.getText());
//                session.beginTransaction();
//                session.persist(user);
//                session.getTransaction().commit();
//                session.close();
//                signupMessage.setText("Account successfully created");
//
//            } catch (Exception e){
//                e.getMessage();
//            }
//
//        }
    }

