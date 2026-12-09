package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.util.HashMap;
import java.util.HashSet;

public class Calderon extends ArtefactoMagico implements EjecutorFuerzas{
    private HashMap<Energia, Double> energiaCarga;
    private HashSet<String> frases;

    public Calderon(double cargaMagica, String nombre, HashSet<String> habitacionesParaGuardar, HashMap<Energia, Double> energiaCarga, HashSet<String> frases) {
        super(cargaMagica, nombre, habitacionesParaGuardar);
        this.energiaCarga = energiaCarga;
        this.frases = frases;
    }

    public HashMap<Energia, Double> getEnergiaCarga() {
        return energiaCarga;
    }

    public void setEnergiaCarga(HashMap<Energia, Double> energiaCarga) {
        this.energiaCarga = energiaCarga;
    }

    public HashSet<String> getFrases() {
        return frases;
    }

    public void setFrases(HashSet<String> frases) {
        this.frases = frases;
    }

    @Override
    public void mantenimiento() {
        setCargaMagica(getCargaMagica() * 1.2);
    }

    @Override
    public boolean ejecutarFuerza(String frase) throws EncantamientoInvalidoException {
        if(!this.frases.contains(frase)){
            throw new EncantamientoInvalidoException("Esa frase no esta en el registro");
        }
        System.out.println("Encendí mi fuego rúnico");
        return true;
    }
}
