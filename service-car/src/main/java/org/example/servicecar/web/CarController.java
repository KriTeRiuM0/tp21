package org.example.servicecar.web;

import org.example.servicecar.entities.Car;
import org.example.servicecar.repositories.CarRepository;
import org.example.servicecar.services.ClientApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Contrôleur REST pour la gestion des voitures.
 */
@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarRepository depot;
    private final ClientApi serviceClients;

    public CarController(CarRepository depot, ClientApi serviceClients) {
        this.depot = depot;
        this.serviceClients = serviceClients;
    }

    /**
     * Crée une nouvelle voiture.
     */
    @PostMapping
    public ResponseEntity<Car> creer(@RequestBody Car donnees) {
        Car voitureSauvegardee = depot.save(donnees);
        return ResponseEntity.ok(voitureSauvegardee);
    }

    /**
     * Liste toutes les voitures avec leurs propriétaires.
     */
    @GetMapping
    public List<Car> listerToutes() {
        return depot.findAll().stream()
                .map(this::enrichirAvecClient)
                .collect(Collectors.toList());
    }

    /**
     * Recherche une voiture par identifiant.
     */
    @GetMapping("/{identifiant}")
    public ResponseEntity<Car> rechercherParId(@PathVariable("identifiant") Long identifiant) {
        return depot.findById(identifiant)
                .map(this::enrichirAvecClient)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Liste les voitures d'un client spécifique.
     */
    @GetMapping("/byClient/{idClient}")
    public List<Car> listerParClient(@PathVariable("idClient") Long idClient) {
        return depot.findByClientId(idClient).stream()
                .map(voiture -> {
                    voiture.setClient(serviceClients.rechercherClientSecurise(idClient));
                    return voiture;
                })
                .collect(Collectors.toList());
    }

    /**
     * Enrichit une voiture avec les données de son propriétaire.
     */
    private Car enrichirAvecClient(Car voiture) {
        if (voiture.getClientId() != null) {
            voiture.setClient(serviceClients.rechercherClientSecurise(voiture.getClientId()));
        }
        return voiture;
    }
}
