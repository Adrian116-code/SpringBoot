package com.delapuente.adrian.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class indexController {

	@GetMapping({"/", "index"})
	public String index() {
		
		return "index";
	}
	
	@PostMapping("/login")
	public String verificar(@RequestParam("usuario") String usuario, @RequestParam("clave") String clave, Model model) {
		
		String ruta = "";
		if (usuario.equals("N00332795@upn.pe") && clave.equals("N00332795")) {
			ruta = "formulario";
			model.addAttribute("mi_usuario", usuario);
		}
		else {
			ruta = "index";
			model.addAttribute("mensaje", "Usuario y clave no validos");
		}
		
		return ruta;
	}
	
	@PostMapping("/respuesta")
    public String respuesta(@RequestParam("cod_alumno")String cod_alumno,
    		@RequestParam("nom_alumno")String nom_alumno,
    		@RequestParam("dni")String dni,
    		@RequestParam("facultad")String facultad,
    		@RequestParam("sexo")String sexo,
    		@RequestParam("fechaNac")String fechaNac,
    		@RequestParam(value = "area", required = false) String[] area,
    		@RequestParam("promedio")String promedio,
    		Model model) {

		String ruta = "";
        if (area == null || area.length == 0) {
            model.addAttribute("error", "Debe seleccionar al menos un área de interés");
            ruta ="formulario";
            return ruta;
        }
        
        model.addAttribute("cod_alumno", cod_alumno);
        model.addAttribute("nom_alumno", nom_alumno);
        model.addAttribute("dni", dni);
        model.addAttribute("facultad", facultad);
        model.addAttribute("sexo", sexo);
        model.addAttribute("fechaNac", fechaNac);
        model.addAttribute("area", area);
        model.addAttribute("promedio", promedio);
        ruta ="respuesta";
        return ruta;
    }
}
