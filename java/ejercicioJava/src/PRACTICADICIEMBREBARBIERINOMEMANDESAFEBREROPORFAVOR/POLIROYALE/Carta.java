package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.POLIROYALE;

public class Carta {
    private String nombre;
    private int danio;
    private int vida;
    private Arena arenaParaDesbloquear;

    public Carta(String nombre, int danio, int vida, Arena arenaParaDesbloquear) {
        this.nombre = nombre;
        this.danio = danio;
        this.vida = vida;
        this.arenaParaDesbloquear = arenaParaDesbloquear;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public Arena getArenaParaDesbloquear() {
        return arenaParaDesbloquear;
    }

    public void setArenaParaDesbloquear(Arena arenaParaDesbloquear) {
        this.arenaParaDesbloquear = arenaParaDesbloquear;
    }
}
