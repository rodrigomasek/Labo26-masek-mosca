package poliBots;

public interface Competitivo {
    boolean compatible(float cmPista);
    double calcularPuntaje(int objCumplidos, float segundos) throws DatosInvalidosException;
    Categoria obtenerCategoria();
}
