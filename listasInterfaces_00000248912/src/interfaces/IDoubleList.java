/**
 * Nombre del archivo: IDoubleList.java
 * Alumno: César Francisco Martínez Gaxiola
 * ID: 00000248912
 */
package interfaces;

/**
 * Interfaz genérica que define métodos adicionales
 * para una lista doblemente enlazada.
 * @param <T> tipo de dato de la lista
 */
public interface IDoubleList<T> {
    int lastIndexOf(T elemento);
    boolean removeLast(T elemento);
}
