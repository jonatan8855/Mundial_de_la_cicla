/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import Model.Competidor;
import Model.Competencia; //  

public class CompetenciaTest {

    @Test
    public void testCalcularGanador() {
        Competidor c1 = new Competidor("Carlos", 12.5);
        Competidor c2 = new Competidor("Ana", 10.2);
        Competidor c3 = new Competidor("Luis", 11.8);

        Competencia competencia = new Competencia();
        competencia.agregarCompetidor(c1);
        competencia.agregarCompetidor(c2);
        competencia.agregarCompetidor(c3);

        // Ejecutar método
        Competidor ganador = competencia.obtenerGanador();

        // Verificar resultado esperado
        assertEquals("Carlos", ganador.getNombre());
    }

    @Test
    public void testAgregarCompetidor() {
        Competencia competencia = new Competencia();
        Competidor nuevo = new Competidor("Pedro", 9.7);

        competencia.agregarCompetidor(nuevo);

        assertEquals(1, competencia.getCantidadCompetidores());
        assertEquals("Pedro", competencia.getCompetidor(0).getNombre());
    }
}
