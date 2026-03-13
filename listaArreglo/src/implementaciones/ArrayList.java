/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;
import interfaces.IList;
import excepciones.ListException;
/**
 *  Implementación de IList creando un arreglo
 * 
 */
public class ArrayList<T> implements IList<T> {
    //Atributos de la clase ArrayList
    private T[] data;
    private int size; 
    private static final int DEFAULT_CAPACITY = 10; //dicta que la capacidad del arraylist será 10
    
    public ArrayList(){
        data = (T[]) new Object[DEFAULT_CAPACITY];
        size = 0;
    }
           
    @Override
    public void add(T o) throws ListException {
        if(size == data.length){
            throw new ListException("Lista llena");
        }
        data[size++] = o; 
    }
    
    @Override
    public T get(int i) throws ListException {
        if(isEmpty()){
            throw new ListException("Lista vacía");
        }
        if(i < 0|| i>= size){
            throw new ListException("Indice fuera de rango");
        }
    return data[i];
    }
    
    @Override
    public boolean isEmpty(){
        return size == 0;
    }

    @Override
    public int size(){
        return size; 
    }

    @Override
    public void set(T o, int i) throws ListException{
        if(isEmpty()){
            throw new ListException("La lista está vacía");
        }
        
        if(i < 0 || i >= size){
            throw new ListException("Índice fuera de rango");
        }
        
        data[i] = o;
       }

    @Override
    public int indexOf(T o){
        for(int i = 0; i < size; i++){
            if(data[i].equals(o)){
                return i;
            }
        }
        return -1; 
    
    }
    
    @Override
public boolean remove(T o) throws ListException {

    if (isEmpty()) {
        throw new ListException("La lista está vacía");
    }

    int index = indexOf(o);

    if (index == -1) {
        return false;
    }

    // mover elementos hacia la izquierda
    for (int i = index; i < size - 1; i++) {
        data[i] = data[i + 1];
    }

    data[size - 1] = null; // limpiar último
    size--;

    return true;
}

    @Override
public void clear() {

    for (int i = 0; i < size; i++) {
        data[i] = null;
    }

    size = 0;
}
    
}
