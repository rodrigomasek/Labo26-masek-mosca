package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.util.HashSet;

public abstract class ArtefactoMagico {
    private double cargaMagica;
    private String nombre;
    private HashSet<String> habitacionesParaGuardar;

    public ArtefactoMagico(double cargaMagica, String nombre, HashSet<String> habitacionesParaGuardar) {
        this.cargaMagica = cargaMagica;
        this.nombre = nombre;
        this.habitacionesParaGuardar = habitacionesParaGuardar;
    }

    public double getCargaMagica() {
        return cargaMagica;
    }

    public void setCargaMagica(double cargaMagica) {
        this.cargaMagica = cargaMagica;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public HashSet<String> getHabitacionesParaGuardar() {
        return habitacionesParaGuardar;
    }

    public void setHabitacionesParaGuardar(HashSet<String> habitacionesParaGuardar) {
        this.habitacionesParaGuardar = habitacionesParaGuardar;
    }

    public abstract void mantenimiento();
}
