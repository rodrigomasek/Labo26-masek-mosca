package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.HALLOWEEN;

import java.time.LocalDate;

public abstract class Habitante {
    private String nombre;
    private LocalDate fechaIngreso;
    private double nivelPoderBase;
    private Sector sector;

    public Habitante(String nombre, LocalDate fechaIngreso, double nivelPoderBase, Sector sector) {
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
        this.nivelPoderBase = nivelPoderBase;
        this.sector = sector;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public double getNivelPoderBase() {
        return nivelPoderBase;
    }

    public void setNivelPoderBase(double nivelPoderBase) {
        this.nivelPoderBase = nivelPoderBase;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public void descansar()
    {
        this.nivelPoderBase += 15;
        if(this.nivelPoderBase > 100){this.nivelPoderBase = 100;}
    }


}
