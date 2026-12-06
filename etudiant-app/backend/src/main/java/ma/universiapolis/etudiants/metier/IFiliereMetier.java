package ma.universiapolis.etudiants.metier;

import java.util.List;

import ma.universiapolis.etudiants.entities.Etudiant;
import ma.universiapolis.etudiants.entities.Filiere;

public interface IFiliereMetier {
	public List<Filiere> getAllFilieres();
	public Filiere getFiliereById(Long id);
	public Filiere addFiliere(Filiere fil);
	public Filiere updateFiliere(Filiere fil,Long id);
	public void deleteFiliere(Long id);

}
