package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.time.LocalDate;
import java.util.HashSet;

public class Espectro extends Habitante implements EjecutorFuerzas{
    private HashSet<String> frases;

    public Espectro(String nombre, LocalDate fechaIngreso, double nivelPoderBase, Sector sector, HashSet<String> frases) {
        super(nombre, fechaIngreso, nivelPoderBase, sector);
        this.frases = frases;
    }

    public HashSet<String> getFrases() {
        return frases;
    }

    public void setFrases(HashSet<String> frases) {
        this.frases = frases;
    }


    @Override
    public boolean ejecutarFuerza(String frase) throws EncantamientoInvalidoException {
        if(!this.frases.contains(frase)){
            throw new EncantamientoInvalidoException("Esa frase no esta en el registro");
        }
        for(int i = 0; i < 4; i++){
            System.out.println(frase);
        }
        return true;
    }
}

