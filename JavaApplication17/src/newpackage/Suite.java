/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author USER
 */
class Suite extends Habitacion {
    private int numHabitaciones;
    private boolean tieneJacuzzi;

    public Suite(int numero, double precioPorNoche, int numHabitaciones, boolean tieneJacuzzi) {
        super(numero, precioPorNoche, 4); // Capacidad fija de 4 personas
        setNumHabitaciones(numHabitaciones);
        this.tieneJacuzzi = tieneJacuzzi;
    }

    public int getNumHabitaciones() { 
        return numHabitaciones; 
    }
    
    public void setNumHabitaciones(int numHabitaciones) {
        if (numHabitaciones < 1) {
            throw new IllegalArgumentException("Una suite debe tener al menos 1 habitación interna.");
        }
        this.numHabitaciones = numHabitaciones;
    }

    public boolean isTieneJacuzzi() { 
        return tieneJacuzzi; 
    }

    @Override
    public String getTipo() { 
        return "SUITE"; 
    }

    @Override
    public void mostrarInformacion() {
        String infoConexion = (getHabitacionConectada() != null) 
                ? " (Conectada a N° " + getHabitacionConectada().getNumero() + ")" : "";
        
        String detalleExtra = numHabitaciones + " habs, Jacuzzi: " + (tieneJacuzzi ? "Sí" : "No") + infoConexion;
        
        System.out.printf("│ %-4d │ %-10s │ S/ %-10.2f │ %-12s │ %-4d │ %-30s │%n",
                getNumero(), getTipo(), getPrecioPorNoche(), getEstado(), getCapacidad(), detalleExtra);
    }
}