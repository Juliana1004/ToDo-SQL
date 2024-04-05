package jala.university.todo.Controllers;

import javafx.event.ActionEvent;

import java.io.IOException;

import static jala.university.todo.Main.changeScene;

public class SingIn {

    public void signUp(ActionEvent e) throws IOException {
        changeScene("/views/SignUp.fxml", "Sign Up", e);
    }
}
