/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;
import excepciones.QueueException;
import interfaces.IQueue;
/**
 *
 * @author jdani
 */
public class CircularQueue<T> implements IQueue<T> {
    
    //Atributos 
    private T[] datos; 
    private int inicio;
    private int fin;
    
    public CircularQueue(int capacidad){
        datos = (T[]) new Object[capacidad];
        inicio = -1; 
        fin = -1;
    }
    
    private boolean full(){
        return(fin + 1) % datos.length == inicio; 
    }
    
    
    @Override
    public void enqueue(T dato) throws QueueException {
        if(full()){
            throw new QueueException("La cola está llena");
        }
        
        if(isEmpty()){
            inicio = 0;
        }
        
        fin = (fin + 1) % datos.length;
        datos[fin] = dato;
    }

    @Override
    public T dequeue() throws QueueException {
                if(isEmpty()){
            throw new QueueException("La cola está vacía");
            
        }

        T elemento = datos[inicio];

        if(inicio == fin){
            inicio = -1;
            fin = -1;
        }else{
            inicio = (inicio + 1) % datos.length;
        }

        return elemento;
    }

    @Override
    public T peek() throws QueueException {
        if(isEmpty()){
            throw new QueueException("La cola está vacía");
        }
        return datos[inicio];
    }

    @Override
    public boolean isEmpty() {
        return inicio == -1;
    }

    @Override
    public int size() {
    if(isEmpty()){
        return 0;
    }
    if(fin >= inicio){
        return fin - inicio + 1; 
    }else{
        return datos.length - inicio + fin + 1;
    }
   
    }

    @Override
    public void clear() {
        inicio = -1;
        fin = -1; 
    }
    
    @Override 
    public String toString(){
                if(isEmpty()){
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        int i = inicio;

        while(true){
            sb.append(datos[i]);

            if(i == fin){
                break;
            }

            sb.append(", ");
            i = (i + 1) % datos.length;
        }

        sb.append("]");
        return sb.toString();
    }
    


}
    

