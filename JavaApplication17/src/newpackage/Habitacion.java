/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// =========================================================================
// 1. CLASE ABSTRACTA BASE: Habitacion
// =========================================================================
abstract class Habitacion {
    private int numero;
    private double precioPorNoche;
    private String estado; // "DISPONIBLE" o "RESERVADA"
    private int capacidad;
    
    // ---------------------------------------------------------------------
    // RELACIÓN REFLEXIVA: Una habitación puede conectarse con otra instancia 
    // de la misma clase Habitacion (Habitaciones contiguas/conectadas).
    // ---------------------------------------------------------------------
    private Habitacion habitacionConectada; 

    // Constructor
    public Habitacion(int numero, double precioPorNoche, int capacidad) {
        setNumero(numero);
        setPrecioPorNoche(precioPorNoche);
        this.estado = "DISPONIBLE"; // Estado inicial por defecto
        setCapacidad(capacidad);
    }

    // Getters y Setters con validaciones
    public int getNumero() { 
        return numero; 
    }
    
    public void setNumero(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de habitación debe ser positivo.");
        }
        this.numero = numero;
    }

    public double getPrecioPorNoche() { 
        return precioPorNoche; 
    }
    
    public void setPrecioPorNoche(double precioPorNoche) {
        if (precioPorNoche <= 0) {
            throw new IllegalArgumentException("El precio por noche debe ser positivo.");
        }
        this.precioPorNoche = precioPorNoche;
    }

    public String getEstado() { 
        return estado; 
    }
    
    public void setEstado(String estado) {
        if (!estado.equals("DISPONIBLE") && !estado.equals("RESERVADA")) {
            throw new IllegalArgumentException("El estado debe ser 'DISPONIBLE' o 'RESERVADA'.");
        }
        this.estado = estado;
    }

    public int getCapacidad() { 
        return capacidad; 
    }
    
    public void setCapacidad(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0.");
        }
        this.capacidad = capacidad;
    }

    // Métodos para gestionar la Relación Reflexiva
    public Habitacion getHabitacionConectada() { 
        return habitacionConectada; 
    }
    
    public void setHabitacionConectada(Habitacion habitacionConectada) { 
        this.habitacionConectada = habitacionConectada; 
    }

    // Método abstracto que obliga a las subclases a definir su tipo
    public abstract String getTipo();

    // Método concreto común
    public double calcularIngresoDiario() {
        return estado.equals("DISPONIBLE") ? precioPorNoche : 0.0;
    }

    // Método abstracto para obligar a cada subclase a formatear su salida
    public abstract void mostrarInformacion();
}