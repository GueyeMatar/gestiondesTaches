package com.tache.gestiondestache.repository;


import com.tache.gestiondestache.model.Tache;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TacheRepository extends JpaRepository<Tache, Long> {

}
