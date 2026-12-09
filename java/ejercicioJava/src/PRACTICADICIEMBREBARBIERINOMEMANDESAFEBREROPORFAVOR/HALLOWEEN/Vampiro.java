package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.time.LocalDate;
import java.util.HashMap;

public class Vampiro extends Habitante implements CanalizadorEnergia{
    private HashMap<Energia, Double> energiaCarga;

    public Vampiro(String nombre, LocalDate fechaIngreso, double nivelPoderBase, Sector sector, HashMap<Energia, Double> energiaCarga) {
        super(nombre, fechaIngreso, nivelPoderBase, sector);
        this.energiaCarga = energiaCarga;
    }

    public HashMap<Energia, Double> getEnergiaCarga() {
        return energiaCarga;
    }

    public void setEnergiaCarga(HashMap<Energia, Double> energiaCarga) {
        this.energiaCarga = energiaCarga;
    }

    @Override
    public void canalizarEnergia(Energia energia, double cant) throws EnergiaInsuficienteException{
        if(this.energiaCarga.containsKey(energia)){
            this.energiaCarga.put(energia, (this.energiaCarga.get(energia) - cant));
        }
        if (this.energiaCarga.get(energia) < 0)
        {
            this.setNivelPoderBase(this.getNivelPoderBase() - 10);
            throw new EnergiaInsuficienteException("Gastaste mas energia de la que tenias");
        }
    }
}
