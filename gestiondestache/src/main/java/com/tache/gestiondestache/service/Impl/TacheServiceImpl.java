package com.tache.gestiondestache.service.Impl;

import com.tache.gestiondestache.exception.TacheNotFoundException;
import com.tache.gestiondestache.model.Statut;
import com.tache.gestiondestache.model.Tache;
import com.tache.gestiondestache.repository.TacheRepository;
import com.tache.gestiondestache.service.TacheCrudService;
import com.tache.gestiondestache.service.TacheStatusService;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class TacheServiceImpl implements TacheCrudService, TacheStatusService{

    private final TacheRepository tacheRepository;

    //Injection par constructeur
    public TacheServiceImpl(TacheRepository tacheRepository) {
        this.tacheRepository = tacheRepository;
    }

    // Lister toutes les tâches
    @Override
    public List<Tache> findAll() {
        return tacheRepository.findAll();
    }

    // Trouver une tâche par ID
    @Override
    public Tache findById(Long id) {
        return tacheRepository.findById(id)
                .orElseThrow(() -> new TacheNotFoundException("Tâche avec id " + id + " non trouvée"));
    }

    // Créer une nouvelle tâche
    @Override
    public Tache create(Tache tache) {
        tache.setStatut(Statut.EN_COURS);
        return tacheRepository.save(tache);
    }

    // Modifier une tâche
    @Override
    public Tache update(Long id, Tache nouvelleTache) {
        Tache tache = tacheRepository.findById(id)
                .orElseThrow(() -> new TacheNotFoundException("Tâche avec id " + id + " non trouvée"));

        tache.setTitre(nouvelleTache.getTitre());
        tache.setDescription(nouvelleTache.getDescription());
        tache.setStatut(nouvelleTache.getStatut());

        return tacheRepository.save(nouvelleTache);
    }

    // Supprimer
    @Override
    public void delete(Long id) {
        Tache tache = findById(id);
        tacheRepository.deleteById(id);
    }

    // Marquer comme terminée
    @Override
    public Tache marquerCommeTerminee(Long id) {
        Tache tache = findById(id);
        tache.setStatut(Statut.TERMINE);
        return tacheRepository.save(tache);
    }

}