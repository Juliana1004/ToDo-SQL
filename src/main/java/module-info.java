module jala.university.todo {
    requires javafx.graphics;
    requires javafx.fxml;
    requires javafx.controls;
    requires java.sql;
    requires mysql.connector.j;

    opens jala.university.todo to javafx.fxml;
    opens jala.university.todo.Controllers to javafx.fxml;
    exports jala.university.todo;
    exports jala.university.todo.Controllers;

}
