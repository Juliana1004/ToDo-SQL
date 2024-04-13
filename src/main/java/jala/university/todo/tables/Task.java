package jala.university.todo.tables;

// Definición de la clase Task
public class Task {
    private String nameT;
    private String description;
    private String category;
    private String status;
    private String expiration_date;
    private String creation_date;

    public Task(String nameT, String description, String category, String status, String expiration_date, String creation_date) {
        this.nameT = nameT;
        this.description = description;
        this.category = category;
        this.status = status;
        this.expiration_date = expiration_date;
        this.creation_date = creation_date;
    }

    public String getNameT() {
        return nameT;
    }
    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public String getExpiration_date() {
        return expiration_date;
    }
    public String getCreation_date() {
        return creation_date;
    }
}
