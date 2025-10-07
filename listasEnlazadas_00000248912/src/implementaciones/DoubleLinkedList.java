/**
 * Nombre del archivo: DoubleLinkedList.java
 * Alumno: César Francisco Martínez Gaxiola
 * ID: 00000248912
 */
package implementaciones;

import interfaces.IDoubleList;

/**
 * Clase genérica que representa una lista doblemente enlazada.
 * @param <T> tipo de dato almacenado
 */
public class DoubleLinkedList<T> implements IDoubleList<T> {

    /** Nodo interno de la lista doblemente enlazada */
    private class Nodo {
        T dato;
        Nodo anterior;
        Nodo siguiente;

        Nodo(T dato) {
            this.dato = dato;
        }
    }

    private Nodo cabeza;
    private Nodo cola;
    private int tamaño;
    private final int capacidad;

    /**
     * Crea una lista doblemente enlazada vacía con una capacidad máxima.
     * @param capacidad tamaño máximo de la lista
     */
    public DoubleLinkedList(int capacidad) {
        this.capacidad = capacidad;
        this.tamaño = 0;
        this.cabeza = null;
        this.cola = null;
    }

    /** Agrega un elemento al final de la lista. */
    public void add(T elemento) {
        if (tamaño >= capacidad) {
            throw new IllegalStateException("La lista está llena.");
        }
        Nodo nuevo = new Nodo(elemento);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }
        tamaño++;
    }

    /** Reemplaza el elemento en una posición específica. */
    public void set(int indice, T elemento) {
        Nodo actual = obtenerNodo(indice);
        actual.dato = elemento;
    }

    /** Elimina la primera ocurrencia del elemento. */
    public boolean remove(T elemento) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(elemento)) {
                eliminarNodo(actual);
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    /** Elimina la última ocurrencia del elemento. */
    @Override
    public boolean removeLast(T elemento) {
        Nodo actual = cola;
        while (actual != null) {
            if (actual.dato.equals(elemento)) {
                eliminarNodo(actual);
                return true;
            }
            actual = actual.anterior;
        }
        return false;
    }

    /** Obtiene el índice de la primera ocurrencia de un elemento. */
    public int indexOf(T elemento) {
        Nodo actual = cabeza;
        int indice = 0;
        while (actual != null) {
            if (actual.dato.equals(elemento)) {
                return indice;
            }
            actual = actual.siguiente;
            indice++;
        }
        return -1;
    }

    /** Obtiene el índice de la última ocurrencia de un elemento. */
    @Override
    public int lastIndexOf(T elemento) {
        Nodo actual = cola;
        int indice = tamaño - 1;
        while (actual != null) {
            if (actual.dato.equals(elemento)) {
                return indice;
            }
            actual = actual.anterior;
            indice--;
        }
        return -1;
    }

    /** Elimina todos los elementos de la lista. */
    public void clear() {
        cabeza = cola = null;
        tamaño = 0;
    }

    /** Devuelve el tamaño actual de la lista. */
    public int size() {
        return tamaño;
    }

    // ===== Métodos auxiliares =====

    /** Obtiene el nodo en una posición específica. */
    private Nodo obtenerNodo(int indice) {
        if (indice < 0 || indice >= tamaño) {
            throw new IndexOutOfBoundsException("Índice fuera de rango.");
        }
        Nodo actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual;
    }

    /** Elimina un nodo específico de la lista. */
    private void eliminarNodo(Nodo nodo) {
        if (nodo.anterior != null) nodo.anterior.siguiente = nodo.siguiente;
        else cabeza = nodo.siguiente;

        if (nodo.siguiente != null) nodo.siguiente.anterior = nodo.anterior;
        else cola = nodo.anterior;

        tamaño--;
    }
}
