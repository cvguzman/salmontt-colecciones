package ui;

import data.GestorDatos;
import model.Producto;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Muestra los elementos
        GestorDatos gestorDatos = new GestorDatos();
        List<Producto> archivoInventario = gestorDatos.subirInventario("centros.txt");

        System.out.println("::::::INVENTARIO SALMONTT::::::");
        // Se implementa un for each para recorrer el archivo centros.txt
        for (Producto producto : archivoInventario) {
            System.out.println(producto);
        }

        System.out.println(" ");

        System.out.println("::::::FILTRO POR AREA PRODUCCION::::::");

        // Se realiza filtro de área produccion
        // Utilizamos Map para crear un nuevo arreglo con el predicado que correspone, en este caso el area de producción.
        // Aprovechamos el método ´collect´ para dividir nuestro arreglo en tipos de área
        //  y el método ´counting´ para contar cuantas veces se repite cada área.
        Map<String, Long> areasDeProduccion = archivoInventario.stream()
                .collect(Collectors.groupingBy(
                        Producto::getAreaProduccion,
                        Collectors.counting()
                ));
        areasDeProduccion.forEach((area, cantidad) -> System.out.println(area + ": " + cantidad));
    }
}
