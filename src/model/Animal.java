package model;
import java.util.Date;

public class Animal {
    private int id_animal;
    private String nom;
    private String espece;
    private String race;
    private Date date_naissance;
    private int id_proprietaire;

    public Animal(int id_animal, String nom, String espece, String race, Date date_naissance, int id_proprietaire) {
        this.id_animal = id_animal;
        this.nom = nom;
        this.espece = espece;
        this.race = race;
        this.date_naissance = date_naissance;
        this.id_proprietaire = id_proprietaire;
    }

    public Animal() {}

    // Getters et setters(Ajouter et modifier les données)
    public int getId_animal() { return id_animal; }
    public void setId_animal(int id_animal) { this.id_animal = id_animal; }

    public String getNom() { return nom; }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEspece() { return espece; }
    public void setEspece(String espece) { this.espece = espece; }

    public String getRace() { return race; }
    public void setRace(String race) { this.race = race; }

    public Date getDate_naissance() { return date_naissance; }
    public void setDate_naissance(Date date_naissance) { this.date_naissance = date_naissance; }

    public int getId_proprietaire() { return id_proprietaire; }
    public void setId_proprietaire(int id_proprietaire) { this.id_proprietaire = id_proprietaire; }

    public static void main(String[] args) {
        Animal a = new Animal(1, "Rex", "Chien", "Berger", new Date(), 10);
        System.out.println("Nom: " + a.getNom());
        System.out.println("Espèce: " + a.getEspece());
        System.out.println("Race: " + a.getRace());
        System.out.println("Date de naissance: " + a.getDate_naissance());
        System.out.println("ID propriétaire: " + a.getId_proprietaire());
    }
}

