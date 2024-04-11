package jala.university.todo.tables;

public class Task {
    private String nameT, description, expiration_date, creation_date;

    public Task(String nameT, String description, String expiration_date, String creation_date) {
        this.nameT = nameT;
        this.description = description;
        this.expiration_date = expiration_date;
        this.creation_date = creation_date;
    }

    public String getNameT() {
        return nameT;
    }

    public void setNameT(String nameT) {
        this.nameT = nameT;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getExpiration_date() {
        return expiration_date;
    }

    public void setExpiration_date(String expiration_date) {
        this.expiration_date = expiration_date;
    }

    public String getCreation_date() {
        return creation_date;
    }

    public void setCreation_date(String creation_date) {
        this.creation_date = creation_date;
    }
}