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

import ma.universiapolis.etudiants.entities.Etudiant;
import ma.universiapolis.etudiants.entities.Filiere;
import ma.universiapolis.etudiants.metier.FiliereMetierImpl;

@RestController
@RequestMapping("/universiapolis")
@CrossOrigin(origins = "http://localhost:4200")

public class FiliereController {
	//IMPLEMENTATION CLASSE METIER
	private FiliereMetierImpl filiereMetier;

    //CONSTRUCTEUR PAR DEFAUT
	public FiliereController(FiliereMetierImpl filiereMetier) {

		this.filiereMetier = filiereMetier;
	}
	
  // GET ALL
	@GetMapping("/filieres")
	public List<Filiere> getAllFilieresFromDB() {
		return this.filiereMetier.getAllFilieres();
		
	}
    //GET BY ID
	@GetMapping("/filieres/{id}")
	public Filiere getFiliereByIdFromDB(@PathVariable("id") Long id) {
		return this.filiereMetier.getFiliereById(id);
		
	}

    // Ajouter une nouvelle filière
    @PostMapping("/filieres")
    public Filiere addFiliereToDB(@RequestBody Filiere filiere) {
        return this.filiereMetier.addFiliere(filiere);
    }

    // Mettre à jour une filière existante
    @PutMapping("/filieres/{id}")
    public Filiere updateFiliereInDB(@PathVariable("id") Long id, @RequestBody Filiere filiere) {
        return this.filiereMetier.updateFiliere(filiere, id);
    }

    // Supprimer une filière par son ID
    @DeleteMapping("/filieres/{id}")
    public void deleteFiliereFromDB(@PathVariable("id") Long id) {
        this.filiereMetier.deleteFiliere(id);
    }
	

}
