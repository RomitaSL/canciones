package com.romilia.canciones.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.romilia.canciones.modelos.Cancion;
import com.romilia.canciones.repositorios.RepositorioCanciones;

@Service
public class ServicioCanciones {
    @Autowired
    private RepositorioCanciones repositorioCanciones;

    //Método para obtener todas las canciones
    public List<Cancion> obtenerTodasLasCanciones(){
		return this.repositorioCanciones.findAll();
	}

	//Método para obtener una canción por id
	public Cancion obtenerCancionPorId(Long id) {
		return this.repositorioCanciones.findById(id).orElse(null);
	}

    //Método para agregar una canción
    public Cancion agregarCancion(Cancion newCancion) {
        return this.repositorioCanciones.save(newCancion);
    }

    //Método para actualizar canción
    public Cancion actualizaCancion(Cancion newCancion){
        return this.repositorioCanciones.save(newCancion);
    }

    //Método para eliminar la canción
    public void eliminaCancion(Long id) {
    this.repositorioCanciones.deleteById(id);
    }

}
