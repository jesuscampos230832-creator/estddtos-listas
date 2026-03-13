/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import excepciones.QueueException;
/**
 *
 * @author jdani
 */
public interface IQueue<T> {
    
    void enqueue(T dato) throws QueueException;
    
    T dequeue() throws QueueException;
    
    T peek() throws QueueException;
    
    boolean isEmpty();
    
    int size();
    
    void clear();
    
    
    
}
