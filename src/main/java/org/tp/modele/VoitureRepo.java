package org.tp.modele;// package org.example.tpcomplet.modele;


import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.tp.modele.Voiture;
import org.springframework.data.repository.CrudRepository;

public interface VoitureRepo extends CrudRepository<Voiture, Long> {}