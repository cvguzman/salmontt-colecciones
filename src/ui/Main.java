package ui;

import data.GestorDatos;
import model.Producto;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        GestorDatos gestorDatos = new GestorDatos();
        List<Producto> archivoInventario = gestorDatos.subirInventario("Inventario.txt");

        System.out.println("::::::INVENTARIO SALMONTT::::::");
        for (Producto producto : archivoInventario) {
            System.out.println(producto);
        }
    }
}
