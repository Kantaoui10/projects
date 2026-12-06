package ma.universiapolis.etudiants.metier;

import java.util.List;

import org.springframework.stereotype.Service;

import ma.universiapolis.etudiants.dao.FiliereRepository;
import ma.universiapolis.etudiants.entities.Filiere;

@Service
public class FiliereMetierImpl implements IFiliereMetier{

	private FiliereRepository filiereRepository;
	
	
	public FiliereMetierImpl(FiliereRepository filiereRepository) {
		
		this.filiereRepository = filiereRepository;
	}

	@Override
	public List<Filiere> getAllFilieres() {
		// TODO Auto-generated method stub
		return this.filiereRepository.findAll();
	}

	@Override
	public Filiere getFiliereById(Long id) {
		
		return this.filiereRepository.findById(id).orElse(null);
	}

	@Override
	public Filiere addFiliere(Filiere fil) {
		// TODO Auto-generated method stub
		return this.filiereRepository.save(fil);
	}

	@Override
	public Filiere updateFiliere(Filiere fil, Long id) {
		Filiere f=getFiliereById(id);
		f.setLibelle(fil.getLibelle());
		return this.filiereRepository.save(f);
	}

	@Override	
	public void deleteFiliere(Long id) {
			Filiere f=getFiliereById(id);
			if (f!=null) {
				this.filiereRepository.deleteById(id);
				
			}
}

}
