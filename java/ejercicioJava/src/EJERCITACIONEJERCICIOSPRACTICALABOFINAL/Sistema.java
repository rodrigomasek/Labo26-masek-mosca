package EJERCITACIONEJERCICIOSPRACTICALABOFINAL;

import java.util.HashMap;
import java.util.HashSet;

public class Sistema {
    private HashMap<Preparacion, Integer> preparacionesYstock;
    private HashMap<Preparacion, Integer> historial;

    public Sistema(HashMap<Preparacion, Integer> preparacionesYstock, HashMap<Preparacion, Integer> historial) {
        this.preparacionesYstock = preparacionesYstock;
        this.historial = historial;
    }

    public HashMap<Preparacion, Integer> getPreparacionesYstock() {
        return preparacionesYstock;
    }

    public void setPreparacionesYstock(HashMap<Preparacion, Integer> preparacionesYstock) {
        this.preparacionesYstock = preparacionesYstock;
    }

    public HashMap<Preparacion, Integer> getHistorial() {
        return historial;
    }

    public void setHistorial(HashMap<Preparacion, Integer> historial) {
        this.historial = historial;
    }

    public void registrarVenta(Vendible producto, int cant)
    {
        try {
            producto.vender(cant);
            this.historial.put((Preparacion) producto, cant + this.historial.get(producto));
            System.out.println("Venta cargada con exito");
        }catch (StockInsuficienteException a)
        {
            System.out.println(a.getMessage());
        }

    }
    public void ingredientesNegativos(Preparacion p)
    {
        if (p.getAzucar() < 0 || p.getHarina() < 0 || p.getHuevos() < 0 || p.getManteca() < 0)
        {
            throw new CantidadesInvalidasException("Ingrediente con cantidades invalidas");
        }
    }
    public void nuevaPreparacion(Preparacion preparacion)
    {
        try {
            ingredientesNegativos(preparacion);
            this.preparacionesYstock.put(preparacion, 1);
            preparacion.setStockHecho(1);
            System.out.println("se ha agregado correctamente la preparacion");

        }catch (CantidadesInvalidasException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public String productosVendibles()
    {
        int cant = 0;
        for (Preparacion p : this.preparacionesYstock.keySet())
        {
            if(p instanceof Vendible) {cant ++;}
        }
        return "la cantidad de productos a la venta son: " + cant;
    }

}








