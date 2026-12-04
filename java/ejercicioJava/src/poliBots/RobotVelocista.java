package poliBots;

public class RobotVelocista extends Robot implements Competitivo{
    private int cantSensores;
    private float velMaxAceleracion;

    public RobotVelocista(float peso, float potencia, double capacidadBateria, float voltaje, float carga, float consumoPorMin, int cantSensores, float velMaxAceleracion) {
        super(peso, potencia, capacidadBateria, voltaje, carga, consumoPorMin);
        this.cantSensores = cantSensores;
        this.velMaxAceleracion = velMaxAceleracion;
    }

    public int getCantSensores() {
        return cantSensores;
    }

    public void setCantSensores(int cantSensores) {
        this.cantSensores = cantSensores;
    }

    public float getVelMaxAceleracion() {
        return velMaxAceleracion;
    }

    public void setVelMaxAceleracion(float velMaxAceleracion) {
        this.velMaxAceleracion = velMaxAceleracion;
    }

    @Override
    public void protocoloDeArranque() {
        System.out.println("Calibrando matriz de sensores ópticos y testeando turbina de succión");
    }

    @Override
    public boolean compatible(float cmPista) {
        return (cmPista >= (10 * this.cantSensores));
    }

    @Override
    public double calcularPuntaje(int objCumplidos, float segundos) throws DatosInvalidosException {
        double puntaje = (objCumplidos * 150)  - (2 * segundos);
        if (objCumplidos < 0 || segundos <= 0){throw new DatosInvalidosException("Los datos de la prueba no son validos");}
        if (puntaje < 0){return 0;}
        return puntaje;
    }

    @Override
    public Categoria obtenerCategoria() {
        if(this.cantSensores >= 6)
        {
            return Categoria.AVANZADOS;
        }
        return Categoria.INICIALES;
    }
}
