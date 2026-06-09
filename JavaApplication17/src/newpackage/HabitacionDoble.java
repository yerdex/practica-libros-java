/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author USER
 */
class HabitacionDoble extends Habitacion {
    private boolean vistaAlMar;

    public HabitacionDoble(int numero, double precioPorNoche, boolean vistaAlMar) {
        super(numero, precioPorNoche, 2); // Capacidad fija de 2 personas
        this.vistaAlMar = vistaAlMar;
    }

    public boolean isVistaAlMar() { 
        return vistaAlMar; 
    }

    @Override
    public String getTipo() { 
        return "DOBLE"; 
    }

    @Override
    public void mostrarInformacion() {
        String infoConexion = (getHabitacionConectada() != null) 
                ? " (Conectada a N° " + getHabitacionConectada().getNumero() + ")" : "";
        
        System.out.printf("│ %-4d │ %-10s │ S/ %-10.2f │ %-12s │ %-4d │ %-30s │%n",
                getNumero(), getTipo(), getPrecioPorNoche(), getEstado(), getCapacidad(),
                (vistaAlMar ? "Vista al mar" : "Sin vista") + infoConexion);
    }
}