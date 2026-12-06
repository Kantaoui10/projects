package ma.universiapolis.etudiants.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ma.universiapolis.etudiants.entities.Filiere;
@Repository
public interface FiliereRepository extends JpaRepository<Filiere, Long>{

}
