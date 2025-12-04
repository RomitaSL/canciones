package com.romilia.canciones.modelos;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "canciones")
public class Cancion {

    // Atributos o columnas de la tabla
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
    @Size(min = 5, message = "Debe tener al menos 5 caracteres de longitud.")
	private String titulo;

    //@Size(min = 3, message = "Debe tener al menos 3 caracteres de longitud.")
	//private String artista;

    @Size(min = 3, message = "Debe tener al menos 3 caracteres de longitud.")

    @Size(min = 3, message = "Debe tener al menos 3 caracteres de longitud.")
	private String album;

    @Size(min = 3, message = "Debe tener al menos 3 caracteres de longitud.")
	private String genero;

    @Size(min = 3, message = "Debe tener al menos 3 caracteres de longitud.")
	private String idioma;
	
	@CreationTimestamp
	@Column(name= "fecha_creacion", updatable=false)
	private LocalDateTime fechaCreacion;
	
	@UpdateTimestamp
	@Column(name= "fecha_actualizacion")
	private LocalDateTime fechaActualizacion;

    //Modificación Artista
    @ManyToOne
    @JoinColumn(name = "id_artista")
    private Artista artista;

    //Constructor vacío
    public Cancion(){

    }

    //Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    //Se modificaron los Getters y Setters
    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
    
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}
