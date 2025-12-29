package org.example.serviceclient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour les opérations sur les clients.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // Recherche par nom
    List<Client> findByNomContainingIgnoreCase(String partieNom);

    // Clients majeurs
    @Query("SELECT c FROM Client c WHERE c.age >= 18")
    List<Client> trouverMajeurs();

    // Clients par tranche d'âge
    List<Client> findByAgeBetween(Float ageMin, Float ageMax);

    // Compter tous les clients
    @Query("SELECT COUNT(c) FROM Client c")
    Long compterTous();
}
