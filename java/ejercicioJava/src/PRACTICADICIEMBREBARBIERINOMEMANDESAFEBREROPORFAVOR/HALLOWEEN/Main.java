package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> frases = new HashSet<>();
        frases.add("frase1");
        frases.add("frase2");
        frases.add("frase3");
        frases.add("frase4");

        HashMap<Energia, Double> energiaCarga = new HashMap<>();
        energiaCarga.put(Energia.BLANCA, 100.0);
        energiaCarga.put(Energia.NEGRA, 100.0);
        energiaCarga.put(Energia.GRIS, 100.0);
        energiaCarga.put(Energia.ROJA, 100.0);

        HashSet<String> habitaciones = new HashSet<>();
        habitaciones.add("habitacion1");
        habitaciones.add("habitacion2");
        habitaciones.add("habitacion3");
        habitaciones.add("habitacion4");

        Bruja b1 = new Bruja("juana", LocalDate.now(), 100, Sector.CALABAZA, energiaCarga, frases);
        Vampiro v1 = new Vampiro("francisco", LocalDate.now(), 200, Sector.CRIPTA, energiaCarga);
        Espectro e1 = new Espectro("Juan", LocalDate.now(), 300, Sector.SOMBRIO, frases);
        Calderon c1 = new Calderon(50, "Simon", habitaciones, energiaCarga, frases);

        HashSet<CanalizadorEnergia> canalizadores = new HashSet<>();
        canalizadores.add(b1);
        canalizadores.add(v1);

        HashSet<EjecutorFuerzas> ejecutoresFuerzas = new HashSet<>();
        ejecutoresFuerzas.add(b1);
        ejecutoresFuerzas.add(c1);
        ejecutoresFuerzas.add(e1);

        Totem t1 = new Totem(25, "totemInmortalidad", habitaciones);

        Mansion m1 = new Mansion(canalizadores, ejecutoresFuerzas, 0);

        b1.descansar();
        t1.mantenimiento();
        c1.mantenimiento();

        m1.iniciarFaseActivacion("frase1");
        m1.iniciarFaseCanalizacion(Energia.ROJA, 100);

    }
}
