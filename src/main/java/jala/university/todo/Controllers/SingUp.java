package jala.university.todo.Controllers;

import javafx.event.ActionEvent;

import java.io.IOException;

import static jala.university.todo.Main.changeScene;

public class SingUp {

    public void signIn(ActionEvent e) throws IOException {
        changeScene("/views/SignIn.fxml", "Sign In", e);
    }
}
