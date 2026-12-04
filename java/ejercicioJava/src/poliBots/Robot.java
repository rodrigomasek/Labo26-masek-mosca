package poliBots;

public abstract class Robot {
    private float peso;
    private float potencia;
    private double capacidadBateria;
    private float voltaje;
    private float carga;
    private float consumoPorMin;

    public Robot(float peso, float potencia, double capacidadBateria, float voltaje, float carga, float consumoPorMin) {
        this.peso = peso;
        this.potencia = potencia;
        this.capacidadBateria = capacidadBateria;
        this.voltaje = voltaje;
        this.carga = carga;
        this.consumoPorMin = consumoPorMin;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getPotencia() {
        return potencia;
    }

    public void setPotencia(float potencia) {
        this.potencia = potencia;
    }

    public double getCapacidadBateria() {
        return capacidadBateria;
    }

    public void setCapacidadBateria(double capacidadBateria) {
        this.capacidadBateria = capacidadBateria;
    }

    public float getVoltaje() {
        return voltaje;
    }

    public void setVoltaje(float voltaje) {
        this.voltaje = voltaje;
    }

    public float getCarga() {
        return carga;
    }

    public void setCarga(float carga) {
        this.carga = carga;
    }

    public float getConsumoPorMin() {
        return consumoPorMin;
    }

    public void setConsumoPorMin(float consumoPorMin) {
        this.consumoPorMin = consumoPorMin;
    }

    public abstract void protocoloDeArranque();
}
