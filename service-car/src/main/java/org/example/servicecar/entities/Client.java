package org.example.servicecar.entities;

import java.util.Objects;

/**
 * DTO représentant un client (reçu du microservice CLIENT).
 */
public class Client {

    private Long id;
    private String nom;
    private Float age;

    public Client() {
        // Constructeur par défaut
    }

    public Client(Long id, String nom, Float age) {
        this.id = id;
        this.nom = nom;
        this.age = age;
    }

    // Factory method
    public static Client creer(Long id, String nom, Float age) {
        return new Client(id, nom, age);
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public Float getAge() {
        return age;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAge(Float age) {
        this.age = age;
    }

    // Méthodes utilitaires
    public boolean estMajeur() {
        return age != null && age >= 18;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Client client = (Client) o;
        return Objects.equals(id, client.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Client[%d] %s", id, nom);
    }
}
