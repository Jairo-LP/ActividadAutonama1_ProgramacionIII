package com.itsqmet.libreria;

import jakarta.persistence.*;

@Entity
@Table(name = "perfil")
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 500)
    private String biografia;

    @Column(unique = true, length = 120)
    private String correo;

    @Column(name = "sitio_web", length = 150)
    private String sitioWeb;

    // Relacion 1:1 con Autor (lado dueno con FK unica)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false, unique = true)
    private Autor autor;

    public Perfil() {
    }

    public Perfil(String biografia, String correo, String sitioWeb, Autor autor) {
        this.biografia = biografia;
        this.correo = correo;
        this.sitioWeb = sitioWeb;
        this.autor = autor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBiografia() { return biografia; }
    public void setBiografia(String biografia) { this.biografia = biografia; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getSitioWeb() { return sitioWeb; }
    public void setSitioWeb(String sitioWeb) { this.sitioWeb = sitioWeb; }

    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
}
