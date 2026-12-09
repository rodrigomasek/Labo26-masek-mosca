package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.POLIROYALE;

public class CartaComun extends Carta{
    private static int elixir = 3;

    public CartaComun(String nombre, int danio, int vida, Arena arenaParaDesbloquear) {
        super(nombre, danio, vida, arenaParaDesbloquear);
    }

    public static int getElixir() {
        return elixir;
    }

    public static void setElixir(int elixir) {
        CartaComun.elixir = elixir;
    }
}
