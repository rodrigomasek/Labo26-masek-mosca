package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.util.HashSet;

public class Mansion {
    private HashSet<CanalizadorEnergia> canalizadores;
    private HashSet<EjecutorFuerzas> ejecutores;
    private int cantErrores;

    public Mansion(HashSet<CanalizadorEnergia> canalizadores, HashSet<EjecutorFuerzas> ejecutores, int cantErrores) {
        this.canalizadores = canalizadores;
        this.ejecutores = ejecutores;
        this.cantErrores = cantErrores;
    }

    public HashSet<CanalizadorEnergia> getCanalizadores() {
        return canalizadores;
    }

    public void setCanalizadores(HashSet<CanalizadorEnergia> canalizadores) {
        this.canalizadores = canalizadores;
    }

    public HashSet<EjecutorFuerzas> getEjecutores() {
        return ejecutores;
    }

    public void setEjecutores(HashSet<EjecutorFuerzas> ejecutores) {
        this.ejecutores = ejecutores;
    }

    public int getCantErrores() {
        return cantErrores;
    }

    public void setCantErrores(int cantErrores) {
        this.cantErrores = cantErrores;
    }

    public void iniciarFaseCanalizacion(Energia energia, double cant)
    {
        for (CanalizadorEnergia c : this.canalizadores)
        {
            try {
                c.canalizarEnergia(energia, cant);
            } catch (EnergiaInsuficienteException e)
            {
                this.cantErrores += 1;
                System.out.println(e.getMessage());
            }
        }
    }

    public void iniciarFaseActivacion(String frase)
    {
        for (EjecutorFuerzas ef : this.ejecutores)
        {
            try {
                ef.ejecutarFuerza(frase);
            }catch (EncantamientoInvalidoException e)
            {
                System.out.println(e.getMessage());
            }
        }
    }
}
