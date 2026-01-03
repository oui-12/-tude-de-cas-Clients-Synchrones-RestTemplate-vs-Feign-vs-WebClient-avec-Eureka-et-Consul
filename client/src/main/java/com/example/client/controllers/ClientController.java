package com.example.client.controllers;

import com.example.client.entities.Client;
import com.example.client.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour gérer les opérations liées aux clients.
 * Expose des endpoints pour la gestion des clients dans le système.
 */
@RestController
@RequestMapping("api/client")
public class ClientController {
    
    @Autowired
    private ClientService service;

    /**
     * Récupère la liste de tous les clients enregistrés dans le système.
     * @return Une liste contenant tous les clients
     */
    @GetMapping
    public List<Client> findAll() {
        return service.findAll();
    }

    /**
     * Récupère un client spécifique par son identifiant unique.
     * @param id L'identifiant du client à récupérer
     * @return Les détails du client demandé
     * @throws Exception Si aucun client n'est trouvé avec l'identifiant fourni
     */
    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return service.findById(id);
    }

    /**
     * Crée un nouveau client dans le système.
     * @param client Les informations du client à créer (au format JSON dans le corps de la requête)
     */
    @PostMapping
    public void save(@RequestBody Client client) {
        service.addClient(client);
    }
}