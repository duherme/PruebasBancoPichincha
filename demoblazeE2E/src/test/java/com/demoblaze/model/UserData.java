package com.demoblaze.model;

/**
 * Modelo que representa las credenciales de un usuario de DemoBlaze.
 */
public class UserData {

    private final String username;
    private final String password;

    public UserData(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    /**
     * Método de fábrica para una lectura más expresiva en los tests.
     */
    public static UserData withCredentials(String username, String password) {
        return new UserData(username, password);
    }

    @Override
    public String toString() {
        return "UserData{username='" + username + "'}";
    }
}

