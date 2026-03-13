/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import excepciones.ListException;
/**
 *
 * @author jdani
 */
public interface IDoubleLinkedList<T> {
    
    void add(T o) throws ListException;
    
    T get(int i) throws ListException; 
    
    boolean isEmpty();
    
    int size();
    
    void set(T o, int i) throws ListException;
    
    boolean remove(T o) throws ListException;
    
    int indexOf(T o);
    
    void clear();
    
    int lastIndexOf(T o);
    
    boolean removeLast() throws ListException;
    
    
}
