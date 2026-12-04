package poliBots;

public class RobotSumo extends Robot implements Competitivo{
    private float fuerzaEmpuje;
    private String tipoChasis;

    public RobotSumo(float peso, float potencia, double capacidadBateria, float voltaje, float carga, float consumoPorMin, float fuerzaEmpuje, String tipoChasis) {
        super(peso, potencia, capacidadBateria, voltaje, carga, consumoPorMin);
        this.fuerzaEmpuje = fuerzaEmpuje;
        this.tipoChasis = tipoChasis;
    }

    public float getFuerzaEmpuje() {
        return fuerzaEmpuje;
    }

    public void setFuerzaEmpuje(float fuerzaEmpuje) {
        this.fuerzaEmpuje = fuerzaEmpuje;
    }

    public String getTipoChasis() {
        return tipoChasis;
    }

    public void setTipoChasis(String tipoChasis) {
        this.tipoChasis = tipoChasis;
    }


    @Override
    public void protocoloDeArranque() {
        System.out.println("Encendiendo motores de alto torque y asegurando la pala frontal");
    }

    @Override
    public boolean compatible(float cmPista) {
        if ((this.getTipoChasis()).toLowerCase().equals("pesado")) {
            return (cmPista >= 100);
        }
        return (cmPista >= 70);
    }

    @Override
    public double calcularPuntaje(int objCumplidos, float segundos) throws DatosInvalidosException{
        double puntaje = (objCumplidos * 100) + (this.fuerzaEmpuje * 2) - (2 * segundos);
        if (objCumplidos < 0 || segundos <= 0){throw new DatosInvalidosException("Los datos de la prueba no son validos");}
        if (puntaje < 0){return 0;}
        return puntaje;
    }

    @Override
    public Categoria obtenerCategoria() {
        if(this.getPeso() >= 5)
        {
            return Categoria.PESADOS;
        }
        return Categoria.LIVIANOS;
    }
}
