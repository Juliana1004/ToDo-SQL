package jala.university.todo.Dbconnection;

public interface DatabaseConnection<T> {

    T getConnection(String dbName);

}
