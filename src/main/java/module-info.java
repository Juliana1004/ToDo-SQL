module jala.university.todo {
    requires javafx.graphics;
    requires javafx.fxml;
    requires javafx.controls;
    requires java.sql;
    requires mysql.connector.j;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming;

    opens  jala.university.todo to org.hibernate.orm.core;
    opens jala.university.todo.Controllers to javafx.fxml;
    exports jala.university.todo;
    exports jala.university.todo.Controllers;
    exports jala.university.todo.tables;
    opens jala.university.todo.tables to org.hibernate.orm.core;

}
