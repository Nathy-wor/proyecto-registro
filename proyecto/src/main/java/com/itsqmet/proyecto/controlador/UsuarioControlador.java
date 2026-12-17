package com.itsqmet.proyecto.controlador;

import com.itsqmet.proyecto.modelo.Usuario;
import com.itsqmet.proyecto.repositorio.UsuarioRepositorio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UsuarioControlador {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @GetMapping("/")
    public String mostrarFormulario(Model model) {

        model.addAttribute("usuario", new Usuario());
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@Valid Usuario usuario, BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            return "formulario";
        }
        usuarioRepositorio.save(usuario);
        model.addAttribute("mensaje", " ¡Usuario guardado con éxito!");
        return "exito";
    }
}
