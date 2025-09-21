package com.taller1_complexivo.Controllers;

import com.taller1_complexivo.Models.Reserva;
import com.taller1_complexivo.Services.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @GetMapping("/home")
    public String listarReservas(Model model, Authentication authentication) {
        List<Reserva> reservas = reservaService.findAll();
        model.addAttribute("reservas", reservas);

        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        model.addAttribute("role", role);

        return "reservation/home";
    }

    @GetMapping({"/add", "/add-reserva"})
    public String mostrarFormularioAgregar(Model model, Authentication authentication) {
        model.addAttribute("reserva", new Reserva());


        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        model.addAttribute("role", role);

        return "reservation/add-category";
    }

    @PostMapping("/add")
    public String guardarReserva(@ModelAttribute Reserva reserva) {
        reservaService.save(reserva);
        return "redirect:/reservas/home";
    }

    @GetMapping({"/edit/{id}", "/edit-reserva/{id}"})
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, Authentication authentication) {
        Reserva reserva = reservaService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada: " + id));
        model.addAttribute("reserva", reserva);

        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));
        model.addAttribute("role", role);

        return "reservation/add-category";
    }


    @PostMapping("/edit/{id}")
    public String actualizarReserva(@PathVariable Long id, @ModelAttribute Reserva reserva) {
        reserva.setId(id);
        reservaService.save(reserva);
        return "redirect:/reservas/home";
    }

    @PostMapping({"/delete/{id}", "/delete-reserva/{id}"})
    public String eliminarReserva(@PathVariable Long id) {
        reservaService.delete(id);
        return "redirect:/reservas/home";
    }
}
