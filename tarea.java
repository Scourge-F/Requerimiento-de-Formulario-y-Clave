package com.example.demo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
public class tarea {

    @GetMapping("/")
    public String formulario() {
        return "dato";
    }

    @PostMapping("/resultado")
    public String resultado(@RequestParam String nombre,
                           @RequestParam String apellido,
                           @RequestParam String fechaNacimiento,
                           Model model) {

        LocalDate fecha = LocalDate.parse(fechaNacimiento, DateTimeFormatter.ISO_DATE);
        String clave = ClaveUtil.crearClave(nombre, apellido, fecha);
        model.addAttribute("clave", clave);
        return "contra";
    }
}

class ClaveUtil {
    static String crearClave(String nombre, String apellido, LocalDate fecha) {
        String n = nombre.length() >= 2 ? nombre.substring(0, 2) : nombre;
        String a = apellido.isEmpty() ? "" : apellido.substring(0,1);
        String anio = String.valueOf(fecha.getYear());
        String ultimosDos = anio.substring(anio.length() - 2);
        int mes = fecha.getMonthValue();
        int dia = fecha.getDayOfMonth();

        return (n + a).toUpperCase() + ultimosDos + String.format("%02d", mes) + String.format("%02d", dia);
    }
}
