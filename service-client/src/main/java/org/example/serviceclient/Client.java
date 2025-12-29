package org.example.serviceclient;

import jakarta.persistence.*;

import java.util.Objects;

/**
 * Entité représentant un client dans le microservice.
 */
@Entity
@Table(name = "tbl_clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_client")
    private Long id;

    @Column(name = "nom_complet", nullable = false)
    private String nom;

    @Column(name = "age_client")
    private Float age;

    public Client() {
        // Constructeur requis par JPA
    }

    public Client(Long id, String nom, Float age) {
        this.id = id;
        this.nom = nom;
        this.age = age;
    }

    // Factory method
    public static Client creer(String nom, Float age) {
        return new Client(null, nom, age);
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

    public String obtenirCategorie() {
        if (age == null)
            return "Inconnu";
        if (age < 18)
            return "Mineur";
        if (age < 65)
            return "Adulte";
        return "Senior";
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
        return String.format("Client[%d] %s, %.0f ans", id, nom, age);
    }
}
