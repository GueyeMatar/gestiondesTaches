package com.tache.gestiondestache.service;

import com.tache.gestiondestache.model.Tache;

public interface TacheStatusService {
    Tache marquerCommeTerminee(Long id);
}
