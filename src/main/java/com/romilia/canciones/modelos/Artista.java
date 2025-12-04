package com.romilia.canciones.modelos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;

@Entity
@Table(name="artistas")
public class Artista {
    // Atributos o columnas de la tabla
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idArtista;

	private String nombre;
	private String apellido;
	private String biografia;
	
    @CreationTimestamp
	@Column(name= "fecha_creacion", updatable=false)
	private LocalDateTime fechaCreacion;

    @UpdateTimestamp
	@Column(name= "fecha_actualizacion")
	private LocalDateTime fechaActualizacion;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Cancion> canciones = new ArrayList<>();
    
    //Constructor vacío
    public Artista() {
		
	}

    //Getters y setters
	public Long getIdArtista() {
		return idArtista;
	}

	public void setIdArtista(Long idArtista) {
		this.idArtista = idArtista;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getBiografia() {
		return biografia;
	}

	public void setBiografia(String biografia) {
		this.biografia = biografia;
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

	public List<Cancion> getCanciones() {
		return canciones;
	}

	public void setCanciones(List<Cancion> canciones) {
		this.canciones = canciones;
	}
    
}
