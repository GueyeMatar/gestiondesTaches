package com.tache.gestiondestache.service;

import com.tache.gestiondestache.model.Tache;

import java.util.List;

public interface TacheCrudService {

    // Lister toutes les tâches
    List<Tache> findAll();

    // Trouver une tâche par ID
    Tache findById(Long id);

    // Ajouter une tâche
    Tache create(Tache tache);

    // Modifier une tâche
    Tache update(Long id, Tache tache);

    // Supprimer une tâche
    void delete(Long id);

}
