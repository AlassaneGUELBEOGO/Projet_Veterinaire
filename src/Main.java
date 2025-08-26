package src;

import dao.ProprietaireDAO;
import dao.AnimalDAO;
import dao.VeterinaireDAO;
import dao.ConsultationDAO;
import model.Proprietaire;
import model.Animal;
import model.Veterinaire;
import model.Consultation;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // === Saisie Proprietaire ===
        System.out.print("Nom du propriétaire : ");
        String nom = scanner.nextLine();

        System.out.print("Prénom du propriétaire : ");
        String prenom = scanner.nextLine();

        System.out.print("Téléphone du propriétaire : ");
        String telephone = scanner.nextLine();

        System.out.print("Adresse du propriétaire : ");
        String adresse = scanner.nextLine();

        ProprietaireDAO proprietaireDAO = new ProprietaireDAO();
        Proprietaire p = new Proprietaire(0, nom, prenom, telephone, adresse);
        proprietaireDAO.ajouterProprietaire(p);

        // === Animal ===
        AnimalDAO animalDAO = new AnimalDAO();
        Animal a = new Animal(0, "Rex", "Chien", "Berger", new Date(), p.getId_proprietaire());
        animalDAO.ajouterAnimal(a);

        // === Veterinaire ===
        VeterinaireDAO vetDAO = new VeterinaireDAO();
        Veterinaire v = new Veterinaire(0, "Zongo", "Moussa", "Chirurgie");
        vetDAO.ajouterVeterinaire(v);

        // === Consultation ===
        ConsultationDAO consultDAO = new ConsultationDAO();
        Consultation c = new Consultation(0, new Date(), "Vaccination", a.getId_animal(), v.getId_veterinaire());
        consultDAO.ajouterConsultation(c);

        // Affichage test
        System.out.println("=== Liste des animaux ===");
        if (animalDAO.getAllAnimaux() != null) {
            for (Animal animal : animalDAO.getAllAnimaux()) {
                System.out.println(animal.getNom() + " (" + animal.getEspece() + ")");
            }
        } else {
            System.out.println("Aucun animal trouvé.");
        }

        System.out.println("=== Liste des vétérinaires ===");
        if (vetDAO.getAllVeterinaires() != null) {
            for (Veterinaire vet : vetDAO.getAllVeterinaires()) {
                System.out.println(vet.getNom() + " - " + vet.getSpecialite());
            }
        } else {
            System.out.println("Aucun vétérinaire trouvé.");
        }

        // Mettre à jour un animal
        // a.setNom("Max");
        // animalDAO.mettreAJourAnimal(a);

        scanner.close();
    }
}
