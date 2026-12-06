package ma.universiapolis.etudiants.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ma.universiapolis.etudiants.entities.Etudiant;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

	Etudiant findByCin(String cin);
	List<Etudiant> findByNomCompletContains(String nomComplet);
	List<Etudiant> findByFiliereId(Long id);

}
