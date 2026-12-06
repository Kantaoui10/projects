package ma.universiapolis.etudiants;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;
import ma.universiapolis.etudiants.dao.EtudiantRepository;
import ma.universiapolis.etudiants.dao.FiliereRepository;
import ma.universiapolis.etudiants.entities.Etudiant;
import ma.universiapolis.etudiants.entities.Filiere;

@SpringBootApplication
public class EtudiantServiceBackendApplication {

	private EtudiantRepository etudiantRepository;
	private FiliereRepository filiereRepository;

	
	public EtudiantServiceBackendApplication(EtudiantRepository etudiantRepository,
			FiliereRepository filiereRepository) {
	
		this.etudiantRepository = etudiantRepository;
		this.filiereRepository = filiereRepository;
	}


	public static void main(String[] args) {
		SpringApplication.run(EtudiantServiceBackendApplication.class, args);
	}
	
	@PostConstruct
	public void initialDB() {
		
		Filiere f1=Filiere.builder().libelle("Génie Informatique").build();
		Filiere f2=Filiere.builder().libelle("Génie Electrique").build();
		Filiere f3=Filiere.builder().libelle("Génie Industriel").build();
		Filiere f4=Filiere.builder().libelle("Génie Civil").build();
		
		this.filiereRepository.saveAll(Arrays.asList(f1,f2,f3,f4));
		
		this.etudiantRepository.save(Etudiant.builder().cin("SH1258").nomComplet("HIBA KADRI").dateNaissance(LocalDate.of(1995, 3, 12)).filiere(f1).build());
		this.etudiantRepository.save(Etudiant.builder().cin("SH4587").nomComplet("MOHAMED ALAOUI").dateNaissance(LocalDate.of(1997, 4, 2)).filiere(f2).build());
		this.etudiantRepository.save(Etudiant.builder().cin("SH98546").nomComplet("OUSSAMA LAHLO").dateNaissance(LocalDate.of(1999, 8, 18)).filiere(f1).build());

		
	}
	
	

}
