package com.example.car.controllers;

import com.example.car.models.CarResponse;
import com.example.car.services.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour gérer les opérations liées aux voitures.
 * Expose des endpoints pour récupérer des informations sur les voitures.
 */
@RestController
@RequestMapping("api/car")
public class CarController {
    
    @Autowired
    private CarService carService;

    /**
     * Récupère la liste de toutes les voitures avec les informations des clients associés.
     * @return Liste des réponses contenant les informations des voitures et leurs propriétaires
     */
    @GetMapping
    public List<CarResponse> findAll() {
        return carService.findAll();
    }

    /**
     * Récupère les détails d'une voiture spécifique par son identifiant.
     * @param id L'identifiant unique de la voiture à récupérer
     * @return Les détails de la voiture avec les informations du client propriétaire
     * @throws Exception Si la voiture n'est pas trouvée
     */
    @GetMapping("/{id}")
    public CarResponse findById(@PathVariable Long id) throws Exception {
        return carService.findById(id);
    }
}