package com.example.car.services;

import com.example.car.entities.Car;
import com.example.car.entities.Client;
import com.example.car.models.CarResponse;
import com.example.car.repositories.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * Service pour gérer les opérations métier liées aux voitures.
 * Ce service communique avec le service client pour récupérer les informations des propriétaires.
 */
@Service
public class CarService {
    
    @Autowired
    private CarRepository carRepository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    // URL du service client (à remplacer par le nom du service avec Eureka/Consul en production)
    private final String URL = "http://localhost:8887/SERVICE-CLIENT";

    /**
     * Récupère toutes les voitures avec leurs propriétaires respectifs.
     * @return Liste des voitures avec les informations des clients associés
     */
    public List<CarResponse> findAll() {
        // Récupère toutes les voitures de la base de données
        List<Car> cars = carRepository.findAll();
        
        // Appel REST synchrone au service client pour obtenir tous les clients
        ResponseEntity<Client[]> response = restTemplate.getForEntity(
            this.URL + "/api/client", 
            Client[].class
        );
        
        Client[] clients = response.getBody();
        
        // Combine les données des voitures avec celles des clients
        return cars.stream()
                  .map(car -> mapToCarResponse(car, clients))
                  .toList();
    }

    /**
     * Convertit une entité Car en objet CarResponse avec les informations du client.
     * @param car L'entité voiture à convertir
     * @param clients Tableau de tous les clients disponibles
     * @return Un objet CarResponse contenant les informations de la voiture et de son propriétaire
     */
    private CarResponse mapToCarResponse(Car car, Client[] clients) {
        // Recherche du client propriétaire de la voiture
        Client foundClient = Arrays.stream(clients)
                .filter(client -> client.getId().equals(car.getClient_id()))
                .findFirst()
                .orElse(null); // Retourne null si aucun client n'est trouvé

        // Construction de l'objet de réponse avec le pattern Builder
        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .client(foundClient)
                .model(car.getModel())
                .build();
    }

    /**
     * Récupère une voiture spécifique par son identifiant avec les informations de son propriétaire.
     * @param id L'identifiant de la voiture à récupérer
     * @return Les informations de la voiture avec les détails du propriétaire
     * @throws Exception Si la voiture n'est pas trouvée
     */
    public CarResponse findById(Long id) throws Exception {
        // Récupération de la voiture par son ID
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new Exception("Voiture non trouvée avec l'ID : " + id));
        
        // Appel REST pour obtenir les informations du client propriétaire
        Client client = restTemplate.getForObject(
            this.URL + "/api/client/" + car.getClient_id(), 
            Client.class
        );
        
        // Construction de la réponse
        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .client(client)
                .model(car.getModel())
                .build();
    }
}
