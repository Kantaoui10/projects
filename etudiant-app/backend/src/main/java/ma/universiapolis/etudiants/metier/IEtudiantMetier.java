package ma.universiapolis.etudiants.metier;

import java.util.List;

import ma.universiapolis.etudiants.entities.Etudiant;

public interface IEtudiantMetier {
	
	public List<Etudiant> getAllEtudiant();
	public Etudiant getEtudiantById(Long id);
	public Etudiant addEtudiant(Etudiant etd);
	public Etudiant updateEtudiant(Etudiant etd,Long id);
	public void deleteEtudiant(Long id);
	public List<Etudiant> getEtudiantsByFiliere(Long id);



}
