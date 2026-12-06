package ma.universiapolis.etudiants.web;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ma.universiapolis.etudiants.dao.EtudiantRepository;
import ma.universiapolis.etudiants.entities.Etudiant;
import ma.universiapolis.etudiants.metier.EtudiantMetierImpl;
import ma.universiapolis.etudiants.metier.IEtudiantMetier;

@RestController
@RequestMapping("/universiapolis")
@CrossOrigin("*")

public class EtudiantController {
	
	
	
	private IEtudiantMetier etudiantMetier;
	

	


	public EtudiantController(IEtudiantMetier etudiantMetier) {
	
		this.etudiantMetier = etudiantMetier;
	}





	@GetMapping("/etudiants")
	public List<Etudiant> getAllEtudinatsFromDB() {
		return this.etudiantMetier.getAllEtudiant();
		
	}
	@GetMapping("/etudiants/{id}")
	public Etudiant getEtudiantByIdFromDB(@PathVariable("id") Long id) {
		return this.etudiantMetier.getEtudiantById(id);
		
	}
	
	@GetMapping("/etudiants/filiere/{id}")
	public List<Etudiant> getEtudiantByFiliereFromDB(@PathVariable("id") Long id) {
		return this.etudiantMetier.getEtudiantsByFiliere(id);
	}
	
	@PostMapping("/etudiants")
	public Etudiant addEtudianttoDB(@RequestBody Etudiant etd) {
		return this.etudiantMetier.addEtudiant(etd);
	}
	
	 @PutMapping("/etudiants/{id}")
	    public Etudiant updateEtudiantInDB(@PathVariable("id") Long id, @RequestBody Etudiant etd) {
	        return this.etudiantMetier.updateEtudiant(etd, id);
	 }

    @DeleteMapping("/etudiants/{id}")
    public void deleteEtudiantFromDB(@PathVariable("id") Long id) {
        this.etudiantMetier.deleteEtudiant(id);
    }

	
	

}
