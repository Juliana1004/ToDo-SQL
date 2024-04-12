package jala.university.todo.tables;

// Definición de la clase Task
public class Task {

    // Atributos privados que representan los datos de la tarea
    private String nameT; // Nombre de la tarea
    private String description; // Descripción de la tarea
    private String expiration_date; // Fecha de vencimiento de la tarea
    private String creation_date; // Fecha de creación de la tarea

    // Constructor de la clase Task
    public Task(String nameT, String description, String expiration_date, String creation_date) {
        // Inicialización de los atributos con los valores proporcionados
        this.nameT = nameT;
        this.description = description;
        this.expiration_date = expiration_date;
        this.creation_date = creation_date;
    }

    // Método getter para obtener el nombre de la tarea
    public String getNameT() {
        return nameT;
    }

    // Método setter para establecer el nombre de la tarea
    public void setNameT(String nameT) {
        this.nameT = nameT;
    }

    // Método getter para obtener la descripción de la tarea
    public String getDescription() {
        return description;
    }

    // Método setter para establecer la descripción de la tarea
    public void setDescription(String description) {
        this.description = description;
    }

    // Método getter para obtener la fecha de vencimiento de la tarea
    public String getExpiration_date() {
        return expiration_date;
    }

    // Método setter para establecer la fecha de vencimiento de la tarea
    public void setExpiration_date(String expiration_date) {
        this.expiration_date = expiration_date;
    }

    // Método getter para obtener la fecha de creación de la tarea
    public String getCreation_date() {
        return creation_date;
    }

    // Método setter para establecer la fecha de creación de la tarea
    public void setCreation_date(String creation_date) {
        this.creation_date = creation_date;
    }
}
