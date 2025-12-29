package org.example.servicecar.entities;

import jakarta.persistence.*;

import java.util.Objects;

/**
 * Entité représentant une voiture dans le microservice.
 */
@Entity
@Table(name = "tbl_voitures")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_voiture")
    private Long id;

    @Column(name = "marque_vehicule", nullable = false)
    private String marque;

    @Column(name = "modele_vehicule")
    private String modele;

    @Column(name = "fk_proprietaire")
    private Long clientId;

    @Transient
    private Client client;

    public Car() {
        // Constructeur par défaut requis par JPA
    }

    public Car(Long id, String marque, String modele, Long clientId) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.clientId = clientId;
    }

    // Factory method
    public static Car creer(String marque, String modele, Long proprietaireId) {
        return new Car(null, marque, modele, proprietaireId);
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public Long getClientId() {
        return clientId;
    }

    public Client getClient() {
        return client;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    // Méthodes utilitaires
    public String obtenirDescriptionComplete() {
        return String.format("%s %s", marque, modele);
    }

    public boolean estAffecte() {
        return clientId != null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Car car = (Car) o;
        return Objects.equals(id, car.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Car[%d] %s %s", id, marque, modele);
    }
}
