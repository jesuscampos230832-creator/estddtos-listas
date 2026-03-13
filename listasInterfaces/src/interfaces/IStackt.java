/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import excepciones.StackException;
/**
 *
 * @author jdani
 */
public interface IStackt<T> {
    
    T pop()throws StackException;
    
    void push(T o) throws StackException;
    
    T peek() throws StackException;
    
    boolean isEmpty();
    
    int size();
    
    void clear();
    
    

}
