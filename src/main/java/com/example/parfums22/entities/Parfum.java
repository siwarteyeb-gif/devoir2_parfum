package com.example.parfums22.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "parfum")
public class Parfum {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marqueParfum;
    private String nomParfum;
    private double prixParfum;
    private String contenanceParfum;
    private LocalDate dateCreation;

    // ✅ Relation ManyToOne vers Genre
    @ManyToOne
    @JoinColumn(name = "idGen")
    private Genre genre;

    public Parfum() {
        super();
    }

    public Parfum(String marqueParfum, String nomParfum, double prixParfum,
                  String contenanceParfum, LocalDate dateCreation, Genre genre) {
        this.marqueParfum = marqueParfum;
        this.nomParfum = nomParfum;
        this.prixParfum = prixParfum;
        this.contenanceParfum = contenanceParfum;
        this.dateCreation = dateCreation;
        this.genre = genre;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMarqueParfum() { return marqueParfum; }
    public void setMarqueParfum(String marqueParfum) { this.marqueParfum = marqueParfum; }

    public String getNomParfum() { return nomParfum; }
    public void setNomParfum(String nomParfum) { this.nomParfum = nomParfum; }

    public double getPrixParfum() { return prixParfum; }
    public void setPrixParfum(double prixParfum) { this.prixParfum = prixParfum; }

    public String getContenanceParfum() { return contenanceParfum; }
    public void setContenanceParfum(String contenanceParfum) { this.contenanceParfum = contenanceParfum; }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }

    // ✅ Getter et Setter pour Genre
    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }

    @Override
    public String toString() {
        return "Parfum [id=" + id +
                ", marqueParfum=" + marqueParfum +
                ", nomParfum=" + nomParfum +
                ", prixParfum=" + prixParfum +
                ", contenanceParfum=" + contenanceParfum +
                ", dateCreation=" + dateCreation +
                ", genre=" + (genre != null ? genre.getNomGen() : "null") + "]";
    }
}