/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Jonatan
 */
public class Competencia {
    
     private String nombreEvento;
    private Equipo[] equipos;
    private int contadorEquipos;

    public Competencia(String nombreEvento) {
        this.nombreEvento = nombreEvento;
        this.equipos = new Equipo[30]; 
        this.contadorEquipos = 0;
    }

    public Competencia() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void agregarEquipo(Equipo e) {
        if (contadorEquipos < equipos.length) {
            equipos[contadorEquipos] = e;
            contadorEquipos++;
        }
    }

    public String generarReporte() {
        String reporte = "=== Competencia: " + nombreEvento + " ===\n";
        for (int i = 0; i < contadorEquipos; i++) {
            reporte += equipos[i].obtenerDatosEquipo() + "\n";
        }
        return reporte;
    }

    @Override
    public String toString() {
        return "Competencia{" + "nombreEvento=" + nombreEvento + ", equipos=" + contadorEquipos + '}';
    }
    
}
