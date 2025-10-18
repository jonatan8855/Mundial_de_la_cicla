/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import Model.Competencia;
import Model.Competidor;
import Model.Equipo;

/**
 *
 * @author Jonatan
 */
public class MundialCicla {

  public static void main(String[] args) {
        Competencia mundial = new Competencia("Mundial de Ciclismo - Cali");

        Equipo colombia = new Equipo("Colombia Pro", "Colombia");
        Equipo españa = new Equipo("España Team", "España");

        Competidor c1 = new Competidor("Jonatan Cuellar", 22, "Colombia", 45, 1.78, 68);
        Competidor c2 = new Competidor("Carlos Pérez", 25, "Colombia", 33, 1.80, 70);
        Competidor c3 = new Competidor("Miguel Torres", 27, "España", 20, 1.75, 67);

        colombia.agregarCompetidor(c1);
        colombia.agregarCompetidor(c2);
        españa.agregarCompetidor(c3);

        mundial.agregarEquipo(colombia);
        mundial.agregarEquipo(españa);

        c1.actualizarRanking(50);
        c2.actualizarRanking();
        c3.actualizarRanking(100);

        System.out.println(mundial.generarReporte());
    }
}
