package model;

import java.util.Date;

public class Consultation {
    private int id_consultation;
    private Date date_consultation;
    private String motif;
    private int id_animal;
    private int id_veterinaire;

    public Consultation(int id_consultation, Date date_consultation, String motif, int id_animal, int id_veterinaire) {
        this.id_consultation = id_consultation;
        this.date_consultation = date_consultation;
        this.motif = motif;
        this.id_animal = id_animal;
        this.id_veterinaire = id_veterinaire;
    }

    public Consultation() {}

    // Getters et setters
    public int getId_consultation() { return id_consultation; }
    public void setId_consultation(int id_consultation) { this.id_consultation = id_consultation; }

    public Date getDate_consultation() { return date_consultation; }
    public void setDate_consultation(Date date_consultation) { this.date_consultation = date_consultation; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public int getId_animal() { return id_animal; }
    public void setId_animal(int id_animal) { this.id_animal = id_animal; }

    public int getId_veterinaire() { return id_veterinaire; }
    public void setId_veterinaire(int id_veterinaire) { this.id_veterinaire = id_veterinaire; }
}

