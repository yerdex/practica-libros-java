/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author USER
 */
class HabitacionSimple extends Habitacion {
    private boolean tieneVentana;

    public HabitacionSimple(int numero, double precioPorNoche, boolean tieneVentana) {
        super(numero, precioPorNoche, 1); // Capacidad fija de 1 persona
        this.tieneVentana = tieneVentana;
    }

    public boolean isTieneVentana() { 
        return tieneVentana; 
    }

    @Override
    public String getTipo() { 
        return "SIMPLE"; 
    }

    @Override
    public void mostrarInformacion() {
        String infoConexion = (getHabitacionConectada() != null) 
                ? " (Conectada a N° " + getHabitacionConectada().getNumero() + ")" : "";
        
        System.out.printf("│ %-4d │ %-10s │ S/ %-10.2f │ %-12s │ %-4d │ %-30s │%n",
                getNumero(), getTipo(), getPrecioPorNoche(), getEstado(), getCapacidad(),
                (tieneVentana ? "Con ventana" : "Sin ventana") + infoConexion);
    }
}