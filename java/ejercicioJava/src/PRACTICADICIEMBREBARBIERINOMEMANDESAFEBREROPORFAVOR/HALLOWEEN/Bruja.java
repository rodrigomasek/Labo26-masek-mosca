package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;

public class Bruja extends Habitante implements CanalizadorEnergia, EjecutorFuerzas{
    private HashMap<Energia, Double> energiaCarga;
    private HashSet<String> frases;

    public Bruja(String nombre, LocalDate fechaIngreso, double nivelPoderBase, Sector sector, HashMap<Energia, Double> energiaCarga, HashSet<String> frases) {
        super(nombre, fechaIngreso, nivelPoderBase, sector);
        this.energiaCarga = energiaCarga;
        this.frases = frases;
    }

    public HashSet<String> getFrases() {
        return frases;
    }

    public void setFrases(HashSet<String> frases) {
        this.frases = frases;
    }

    public HashMap<Energia, Double> getEnergiaCarga() {
        return energiaCarga;
    }

    public void setEnergiaCarga(HashMap<Energia, Double> energiaCarga) {
        this.energiaCarga = energiaCarga;
    }

    @Override
    public void canalizarEnergia(Energia energia, double cant) throws EnergiaInsuficienteException{
        if(energia.equals(Energia.ROJA)){cant /= 2;}
        if(this.energiaCarga.get(energia) < cant || !(this.energiaCarga.containsKey(energia)))
        {
            throw new EnergiaInsuficienteException("La energia no es suficiente");
        }
        this.energiaCarga.put(energia, (this.energiaCarga.get(energia) - cant));
    }

    @Override
    public boolean ejecutarFuerza(String frase) throws EncantamientoInvalidoException {
        if(!this.frases.contains(frase)){
            throw new EncantamientoInvalidoException("Esa frase no esta en el registro");
        }
        System.out.println(frase.toUpperCase());
        return true;
    }
}
