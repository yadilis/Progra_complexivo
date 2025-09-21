package com.taller1_complexivo.Models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "reservas")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreCliente;
    private String correo;
    private String telefono;
    private int cantidadPersonas;
    private LocalDate fechaReserva;
    private String horaReserva;
    private String tipoEntrada;
    private String observaciones;
    private boolean visitaGuiada;



    public Reserva() {}


    public Reserva(String nombreCliente, String correo, String telefono, int cantidadPersonas,
                   LocalDate fechaReserva, String horaReserva, String tipoEntrada,
                   String observaciones, boolean visitaGuiada, String estado) {
        this.nombreCliente = nombreCliente;
        this.correo = correo;
        this.telefono = telefono;
        this.cantidadPersonas = cantidadPersonas;
        this.fechaReserva = fechaReserva;
        this.horaReserva = horaReserva;
        this.tipoEntrada = tipoEntrada;
        this.observaciones = observaciones;
        this.visitaGuiada = visitaGuiada;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public String getHoraReserva() {
        return horaReserva;
    }

    public void setHoraReserva(String horaReserva) {
        this.horaReserva = horaReserva;
    }

    public String getTipoEntrada() {
        return tipoEntrada;
    }

    public void setTipoEntrada(String tipoEntrada) {
        this.tipoEntrada = tipoEntrada;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean isVisitaGuiada() {
        return visitaGuiada;
    }

    public void setVisitaGuiada(boolean visitaGuiada) {
        this.visitaGuiada = visitaGuiada;
    }


}
