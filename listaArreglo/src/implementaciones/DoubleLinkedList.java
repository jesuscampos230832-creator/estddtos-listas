/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import interfaces.IDoubleLinkedList;
import excepciones.ListException;

/**
 *
 * @author jdani
 */
public class DoubleLinkedList<T> implements IDoubleLinkedList<T> {
    
    private class Nodo{
    T dato; 
    Nodo siguiente;
    Nodo anterior;
    
    Nodo(T dato){
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }    
    }
    
    private Nodo p;
    private int tamaño;
    
    public DoubleLinkedList(){
        p = null;
        tamaño = 0; 
    }
    
    @Override
    public int indexOf(T o){
        Nodo a = p;
        int index = 0; 
        
        while(a != null){
            if(a.dato.equals(o)){
                return index;
            }
            a = a.siguiente;
            index++;
        }
        
        return -1;
    }
    
    
    @Override
    public void set(T dato, int i) throws ListException {
        if(isEmpty()){
            throw new ListException("Lista vacía");
        }

        if (i < 0 || i >= tamaño){
            throw new ListException("Indice fuera de rango");
        }
        
        Nodo a = p; 
        
        for(int j = 0; j < i; j++){
            a = a.siguiente;
        }
        
        a.dato = dato;
    
    }
    
    @Override
    public boolean remove(T dato) throws ListException{
        if(isEmpty()){
            throw new ListException("Lista vacia");
        }
        
        if(p.dato.equals(dato)){
            p = p.siguiente; 
            if(p != null){
                p.anterior = null;
            }
            tamaño--; 
            return true; 
        }
        
        Nodo a = p; 
        
        while(a.siguiente != null){
            if(a.siguiente.dato.equals(dato)){
                if(a.anterior!=null){
                    a.anterior.siguiente = a.siguiente;
                }
                
                if(a.siguiente != null){
                    a.siguiente.anterior = a.siguiente;
                }
                
                tamaño--;
                return true;
                
            }
            a = a.siguiente; 
        }
       return false;  
    }
    
    @Override 
    public boolean isEmpty(){
        return tamaño == 0; 
    }
    
    
    @Override
    public int size(){
        return tamaño;
    }
    
    @Override
    public void clear(){
        p = null;
        tamaño = 0;
    }
    
    @Override
    public T get(int i) throws ListException{
        if(isEmpty()){
            throw new ListException("Lista Vacia");
        }
    
        if(i < 0 || i >= tamaño){
            throw new ListException("Indice fuera de rango");
        }
        
        Nodo a = p; 
        
        for(int j = 0; j < i; i++){
            a = a.siguiente;
        }
        
        return a.dato;
        
    }
    
    @Override
    public void add(T dato) throws ListException{
        Nodo nuevo = new Nodo(dato);
        
        if(isEmpty()){
            p = nuevo;
        } else {
            Nodo a = p;
            
            while(a.siguiente!= null){
                a = a.siguiente; 
            }
            
            a.siguiente =  nuevo; 
            nuevo.anterior = a; 
            
        }
    }
    
    @Override
    public int lastIndexOf(T dato){
        Nodo a = p;
        int index = 0;
        int ultimo = -1;
        
        while(a != null){
            if(a.dato.equals(dato)){
                ultimo = index;
            }
            a = a.siguiente; 
            index++;
        }
    
        return ultimo;
    }
    
    
    @Override
    public boolean removeLast() throws ListException{
        Nodo a = p;
        if(isEmpty()){
            throw new ListException("Lista vacia");
        }
        
        while(a.siguiente.siguiente!=null){
            a = a.siguiente;
        }
        a.siguiente = null;
        return true;
    
    }
}
