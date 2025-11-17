package model;

public class Producto {
    private String nombreProducto;
    private String areaProduccion;
    private int cantidadTonelada;

    public  Producto() {}

    // Se crea el constructor con parámetros
    public  Producto(String nombreProducto, String areaProduccion, int cantidadTonelada) {
        this.nombreProducto = nombreProducto;
        this.areaProduccion = areaProduccion;
        this.cantidadTonelada = cantidadTonelada;
    }

    // Se crean los accesores
    public String getNombreProducto() {
        return nombreProducto;
    }

    public String getAreaProduccion() {
        return areaProduccion;
    }

    public int getCantidadTonelada() {
        return cantidadTonelada;
    }

    // Se crean los modificadores
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public void setAreaProduccion(String areaProduccion) {
        this.areaProduccion = areaProduccion;
    }

    public void setCantidadTonelada(int cantidadTonelada) {
        this.cantidadTonelada = cantidadTonelada;
    }

    // Creamos un toStrin() para acceder mas facilmente a la información
    public String toString() {
        return "Producto{"  +
                "nombreProducto=' " + nombreProducto + '\'' +
                ", areaProduccion=' " + areaProduccion + '\'' +
                ", cantidadTonelada=' " + cantidadTonelada +
                '}';
    }

}
