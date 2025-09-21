package com.taller1_complexivo.Repository;

import com.taller1_complexivo.Models.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByFechaReserva(LocalDate fechaReserva);
    List<Reserva> findByNombreCliente(String nombreCliente);
}
