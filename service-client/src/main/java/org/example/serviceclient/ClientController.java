package org.example.serviceclient;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des clients.
 */
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientRepository depot;

    public ClientController(ClientRepository depot) {
        this.depot = depot;
    }

    /**
     * Liste tous les clients.
     */
    @GetMapping
    public ResponseEntity<List<Client>> listerTous() {
        List<Client> resultats = depot.findAll();
        return ResponseEntity.ok(resultats);
    }

    /**
     * Recherche un client par identifiant.
     */
    @GetMapping("/{identifiant}")
    public ResponseEntity<Client> rechercherParId(@PathVariable("identifiant") Long identifiant) {
        return depot.findById(identifiant)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée un nouveau client.
     */
    @PostMapping
    public ResponseEntity<Client> creer(@RequestBody Client donnees) {
        Client clientSauvegarde = depot.save(donnees);
        return ResponseEntity.status(HttpStatus.CREATED).body(clientSauvegarde);
    }

    /**
     * Met à jour un client existant.
     */
    @PutMapping("/{identifiant}")
    public ResponseEntity<Client> modifier(
            @PathVariable("identifiant") Long identifiant,
            @RequestBody Client modifications) {

        return depot.findById(identifiant)
                .map(existant -> {
                    existant.setNom(modifications.getNom());
                    existant.setAge(modifications.getAge());
                    return ResponseEntity.ok(depot.save(existant));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Supprime un client.
     */
    @DeleteMapping("/{identifiant}")
    public ResponseEntity<Void> supprimer(@PathVariable("identifiant") Long identifiant) {
        if (!depot.existsById(identifiant)) {
            return ResponseEntity.notFound().build();
        }
        depot.deleteById(identifiant);
        return ResponseEntity.noContent().build();
    }
}