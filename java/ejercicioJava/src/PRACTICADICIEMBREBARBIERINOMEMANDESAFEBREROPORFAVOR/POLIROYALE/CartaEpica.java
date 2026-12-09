package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.POLIROYALE;

public class CartaEpica extends Carta{
    private int cooldown;

    public CartaEpica(String nombre, int danio, int vida, Arena arenaParaDesbloquear, int cooldown) {
        super(nombre, danio, vida, arenaParaDesbloquear);
        this.cooldown = cooldown;
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }
}
