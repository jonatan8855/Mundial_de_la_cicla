/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Jonatan
 */
public class Competidor {
    
    private String nombre;
    private int edad;
    private String pais;
    private int rankingMundial;
    private double estatura;
    private double peso;
    private int puntos;

    public Competidor(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
        this.puntos = 0;
    }

    
    public void actualizarRanking(int puntosObtenidos) {
        this.puntos += puntosObtenidos;
        this.rankingMundial -= puntosObtenidos / 10;
        if (rankingMundial < 1) rankingMundial = 1;
    }

   
    public void actualizarRanking() {
        this.rankingMundial--;
        if (rankingMundial < 1) rankingMundial = 1;
    }

    public String obtenerDatos() {
        return nombre + " (" + pais + ") - Ranking: " + rankingMundial + " - Puntos: " + puntos;
    }

    
    public String getNombre() { return nombre; }
    public int getRankingMundial() { return rankingMundial; }
    public int getPuntos() { return puntos; }

    @Override
    public String toString() {
        return "Competidor{" + "nombre=" + nombre + ", pais=" + pais + ", ranking=" + rankingMundial + '}';
    }
    
}
