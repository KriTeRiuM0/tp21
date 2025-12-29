package org.example.servicecar.services;

import org.example.servicecar.entities.Client;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Service pour accéder aux données clients via WebClient réactif.
 */
@Service
public class ClientApi {

    private final WebClient.Builder clientBuilder;
    private static final String SERVICE_URL = "http://SERVICE-CLIENT/api/clients/";

    public ClientApi(WebClient.Builder clientBuilder) {
        this.clientBuilder = clientBuilder;
    }

    /**
     * Recherche un client par son identifiant.
     */
    public Client findClientById(Long identifiant) {
        return clientBuilder.build()
                .get()
                .uri(SERVICE_URL + identifiant)
                .retrieve()
                .bodyToMono(Client.class)
                .block();
    }

    /**
     * Recherche un client de manière sécurisée (retourne null en cas d'erreur).
     */
    public Client rechercherClientSecurise(Long identifiant) {
        try {
            return findClientById(identifiant);
        } catch (Exception e) {
            return creerClientParDefaut(identifiant);
        }
    }

    private Client creerClientParDefaut(Long identifiant) {
        Client client = new Client();
        client.setId(identifiant);
        client.setNom("Client indisponible");
        return client;
    }
}