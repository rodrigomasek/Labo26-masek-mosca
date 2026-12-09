package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.util.HashSet;

public class Totem extends ArtefactoMagico{
    public Totem(double cargaMagica, String nombre, HashSet<String> habitacionesParaGuardar) {
        super(cargaMagica, nombre, habitacionesParaGuardar);
    }
    @Override
    public void mantenimiento()
    {
        for (String h : getHabitacionesParaGuardar())
        {
            System.out.println(h);
        }
    }
}
