/**
 * PruebaDoubleLinkedList.java
 * Alumno: César Francisco Martínez Gaxiola
 * ID: 00000248912
 */
package pruebas;

import implementaciones.DoubleLinkedList;

public class PruebaDoubleLinkedList {
    public static void main(String[] args) {
        System.out.println(" Prueba con Integer ");
        DoubleLinkedList<Integer> listaEnteros = new DoubleLinkedList<>(5);
        listaEnteros.add(10);
        listaEnteros.add(20);
        listaEnteros.add(10);

        System.out.println("Primera ocurrencia de 10: " + listaEnteros.indexOf(10));
        System.out.println("Última ocurrencia de 10: " + listaEnteros.lastIndexOf(10));

        listaEnteros.remove(10);
        listaEnteros.removeLast(10);
        System.out.println("Tamaño después de eliminar: " + listaEnteros.size());

        System.out.println("\n Prueba con String ");
        DoubleLinkedList<String> listaCadenas = new DoubleLinkedList<>(5);
        listaCadenas.add("A");
        listaCadenas.add("B");
        listaCadenas.add("A");

        System.out.println("Primera ocurrencia de A: " + listaCadenas.indexOf("A"));
        System.out.println("Última ocurrencia de A: " + listaCadenas.lastIndexOf("A"));

        listaCadenas.remove("A");
        listaCadenas.removeLast("A");
        System.out.println("Tamaño después de eliminar: " + listaCadenas.size());
    }
}
