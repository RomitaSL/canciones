package com.romilia.canciones.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.romilia.canciones.modelos.Cancion;
import com.romilia.canciones.servicios.ServicioCanciones;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;





@Controller
public class ControladorCanciones {
    //Conexión al servicio
    @Autowired
    private ServicioCanciones servicioCanciones;

    // Ruta que muestra la lista de canciones
    @GetMapping("/canciones")
    public String desplegarCanciones(Model modelo) {
        modelo.addAttribute("listaCanciones", servicioCanciones.obtenerTodasLasCanciones());
        return "canciones.jsp";
    }

    // Ruta que muestra el detalle de la cancion según id
    @GetMapping("/canciones/detalle/{id}")
	public String desplegarDetalleCancion(@PathVariable ("id") Long id, Model modelo) {
		modelo.addAttribute("cancion", servicioCanciones.obtenerCancionPorId(id));
		return "detalleCancion.jsp";
	}

    //Ruta al fromulario para agregar canción
    @GetMapping("/canciones/formulario/agregar")
    public String formularioAgregarCancion(Model modelo) {
        modelo.addAttribute("cancion", new Cancion());
        return "agregarCancion.jsp";
    }
    
    // Ruta que agrega la canción del formulario
    @PostMapping("/canciones/procesa/agregar")
    public String procesarAgregarCancion(@Valid @ModelAttribute("cancion") Cancion newCancion,
                                            BindingResult validaciones) {
        if(validaciones.hasErrors()){
            return "agregarCancion.jsp";
        }
        this.servicioCanciones.agregarCancion(newCancion);
        return "redirect:/canciones";
    }
    
    // Ruta al formulario para actualizar una canción
    @GetMapping("/canciones/formulario/editar/{id}")
    public String formularioEditarCancion(@ModelAttribute("cancion") Cancion cancion, Model modelo, @PathVariable("id") Long id) {
        Cancion cancionActualizar = this.servicioCanciones.obtenerCancionPorId(id);
        modelo.addAttribute("cancion", cancionActualizar);
        return "editarCancion.jsp";
    }

    // Ruta que actualiza los cambios del formulario
    @PutMapping("/canciones/procesa/editar/{id}")
    public String procesarEditarCancion(@PathVariable Long id, 
                                        @Valid @ModelAttribute Cancion cancion, 
                                        BindingResult validaciones) {
        if (validaciones.hasErrors()) {
            return "editarCancion.jsp";
        }
        cancion.setId(id);
        this.servicioCanciones.actualizaCancion(cancion);
        return "redirect:/canciones";
    }
    // Ruta para eliminar canción
    @DeleteMapping("/canciones/eliminar/{id}")
    public String procesarEliminarCancion(@PathVariable Long id) {
        this.servicioCanciones.eliminaCancion(id);
        return "redirect:/canciones";
    }
}
