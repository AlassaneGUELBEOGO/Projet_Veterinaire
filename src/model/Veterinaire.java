package model;

public class Veterinaire {
    private int id_veterinaire;
    private String nom;
    private String prenom;
    private String specialite;

    public Veterinaire(int id_veterinaire, String nom, String prenom, String specialite) {
        this.id_veterinaire = id_veterinaire;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
    }

    public Veterinaire() {}

    // Getters et setters
    public int getId_veterinaire() { return id_veterinaire; }
    public void setId_veterinaire(int id_veterinaire) { this.id_veterinaire = id_veterinaire; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
}

