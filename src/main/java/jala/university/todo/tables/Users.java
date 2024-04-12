package jala.university.todo.tables;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "userT")
public class Users {

    @Id
    @Column(name = "email")
    private String email; // Atributo que representa el correo electrónico del usuario

    @Column(name = "nameU")
    private String name; // Atributo que representa el nombre del usuario

    @Column(name = "lastnameU")
    private String lastname; // Atributo que representa el apellido del usuario

    @Column(name = "passwordU")
    private String password; // Atributo que representa la contraseña del usuario

    public Users() {
        // Constructor vacío
    }

    /***
     * Constructor de la clase Users
     *
     * @param email Correo electrónico del usuario
     * @param name Nombre del usuario
     * @param lastname Apellido del usuario
     * @param password Contraseña del usuario
     */
    public Users(String email, String name, String lastname, String password) {
        this.email = email;
        this.name = name;
        this.lastname = lastname;
        this.password = password;
    }

    /**
     * Método para obtener el correo electrónico del usuario
     *
     * @return El correo electrónico del usuario
     */
    public String getEmail() {
        return email;
    }

    /**
     * Método para establecer el correo electrónico del usuario
     *
     * @param email El nuevo correo electrónico del usuario
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Método para obtener el nombre del usuario
     *
     * @return El nombre del usuario
     */
    public String getName() {
        return name;
    }

    /**
     * Método para establecer el nombre del usuario
     *
     * @param name El nuevo nombre del usuario
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Método para obtener el apellido del usuario
     *
     * @return El apellido del usuario
     */
    public String getLastname() {
        return lastname;
    }

    /**
     * Método para establecer el apellido del usuario
     *
     * @param lastname El nuevo apellido del usuario
     */
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    /**
     * Método para obtener la contraseña del usuario
     *
     * @return La contraseña del usuario
     */
    public String getPassword() {
        return password;
    }

    /**
     * Método para establecer la contraseña del usuario
     *
     * @param password La nueva contraseña del usuario
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
