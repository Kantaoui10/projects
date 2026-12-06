package ma.universiapolis.etudiants.metier;

import java.util.List;

import org.springframework.stereotype.Service;

import ma.universiapolis.etudiants.dao.EtudiantRepository;
import ma.universiapolis.etudiants.entities.Etudiant;

@Service
public class EtudiantMetierImpl implements IEtudiantMetier{

	private EtudiantRepository etudiantRepository;
	
	
	
	public EtudiantMetierImpl(EtudiantRepository etudiantRepository) {
	
		this.etudiantRepository = etudiantRepository;
	}

	//find all etud
	@Override
	public List<Etudiant> getAllEtudiant() {
		return this.etudiantRepository.findAll();
	}

	//find by id
	@Override
	public Etudiant getEtudiantById(Long id) {
		return this.etudiantRepository.findById(id).orElse(null);
	}

	//ajouter etud
	@Override
	public Etudiant addEtudiant(Etudiant etd) {
		return this.etudiantRepository.save(etd);
	}

	// mise a jour etud
	@Override
	public Etudiant updateEtudiant(Etudiant etd, Long id) {
		//entitie nommn3ndk = getbyid methode
		Etudiant updatedEtd=getEtudiantById(id);
		updatedEtd.setCin(etd.getCin());
		updatedEtd.setNomComplet(etd.getNomComplet());
		updatedEtd.setDateNaissance(etd.getDateNaissance());
		updatedEtd.setFiliere(etd.getFiliere());
		return this.etudiantRepository.save(updatedEtd);
	}

	@Override
	public void deleteEtudiant(Long id) {
		Etudiant etd=getEtudiantById(id);
		if (etd!=null) {
			this.etudiantRepository.deleteById(id);
		}
		
	}

	@Override
	public List<Etudiant> getEtudiantsByFiliere(Long id) {
		return this.etudiantRepository.findByFiliereId(id);
	}

}
