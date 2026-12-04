package poliBots;

public class RobotPrototipo extends Robot{
    private String version;
    private int cansServos;

    public RobotPrototipo(float peso, float potencia, double capacidadBateria, float voltaje, float carga, float consumoPorMin, String version, int cansServos) {
        super(peso, potencia, capacidadBateria, voltaje, carga, consumoPorMin);
        this.version = version;
        this.cansServos = cansServos;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public int getCansServos() {
        return cansServos;
    }

    public void setCansServos(int cansServos) {
        this.cansServos = cansServos;
    }


    @Override
    public void protocoloDeArranque() {
        System.out.println("Verificando puerto serie e iniciando autodiagnóstico de software");
    }
}
