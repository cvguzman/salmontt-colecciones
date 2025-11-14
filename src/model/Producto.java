package model;

public class Producto {
    private String nombreProducto;
    private String areaProduccion;
    private int cantidadTonelada;

    public  Producto() {}

    public  Producto(String nombreProducto, String areaProduccion, int cantidadTonelada) {
        this.nombreProducto = nombreProducto;
        this.areaProduccion = areaProduccion;
        this.cantidadTonelada = cantidadTonelada;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public String getAreaProduccion() {
        return areaProduccion;
    }

    public int getCantidadTonelada() {
        return cantidadTonelada;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public void setAreaProduccion(String areaProduccion) {
        this.areaProduccion = areaProduccion;
    }

    public void setCantidadTonelada(int cantidadTonelada) {
        this.cantidadTonelada = cantidadTonelada;
    }

    public String toString() {
        return "Producto{"  +
                "nombreProducto=' " + nombreProducto + '\'' +
                ", areaProduccion=' " + areaProduccion + '\'' +
                ", cantidadTonelada=' " + cantidadTonelada +
                '}';
    }

}
