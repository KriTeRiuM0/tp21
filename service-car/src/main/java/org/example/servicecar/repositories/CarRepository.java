package org.example.servicecar.repositories;

import org.example.servicecar.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour les operations sur les voitures.
 */
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    // Voitures d'un client
    List<Car> findByClientId(Long idProprietaire);

    // Recherche par marque
    List<Car> findByMarqueIgnoreCase(String marque);

    // Voitures sans proprietaire
    @Query("SELECT c FROM Car c WHERE c.clientId IS NULL")
    List<Car> trouverVoituresDisponibles();

    // Compter les voitures d'un client
    @Query("SELECT COUNT(c) FROM Car c WHERE c.clientId = :idClient")
    Long compterVoituresClient(@Param("idClient") Long idClient);

    // Recherche par marque et modele
    List<Car> findByMarqueAndModeleIgnoreCase(String marque, String modele);
}