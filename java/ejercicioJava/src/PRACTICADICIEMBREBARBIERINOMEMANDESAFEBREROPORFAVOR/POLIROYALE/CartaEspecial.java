package PRACTICADICIEMBREBARBIERINOMEMANDESAFEBREROPORFAVOR.POLIROYALE;

public class CartaEspecial extends Carta{
    private int elixir;
    private int nivelParaDesbloquear;

    public CartaEspecial(String nombre, int danio, int vida, Arena arenaParaDesbloquear, int elixir, int nivelParaDesbloquear) {
        super(nombre, danio, vida, arenaParaDesbloquear);
        this.elixir = elixir;
        this.nivelParaDesbloquear = nivelParaDesbloquear;
    }

    public int getElixir() {
        return elixir;
    }

    public void setElixir(int elixir) {
        this.elixir = elixir;
    }

    public int getNivelParaDesbloquear() {
        return nivelParaDesbloquear;
    }

    public void setNivelParaDesbloquear(int nivelParaDesbloquear) {
        this.nivelParaDesbloquear = nivelParaDesbloquear;
    }
}
