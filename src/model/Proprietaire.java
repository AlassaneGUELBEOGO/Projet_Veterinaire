package model;

public class Proprietaire {
    private int id_proprietaire;
    private String nom;
    private String prenom;
    private String telephone;
    private String adresse;

    public Proprietaire(int id_proprietaire, String nom, String prenom, String telephone, String adresse) {
        this.id_proprietaire = id_proprietaire;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.adresse = adresse;
    }

    public Proprietaire() {}

    // Getters et setters
    public int getId_proprietaire() { return id_proprietaire; }
    public void setId_proprietaire(int id_proprietaire) { this.id_proprietaire = id_proprietaire; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
}