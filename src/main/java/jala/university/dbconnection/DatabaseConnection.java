package jala.university.dbconnection;

public interface DatabaseConnection<T> {

    T getConnection(String dbName);

}
