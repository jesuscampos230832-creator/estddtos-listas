/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;
import interfaces.IStackt;
import excepciones.StackException;
import excepciones.ListException;
/**
 *
 * @author jdani
 */
public class ArrayListStack<T> extends ArrayList<T> implements IStackt<T> {
    
    public ArrayListStack(){
        super();
    }
   
   @Override
   public boolean isEmpty(){
       return super.isEmpty();
   }
   
   @Override
   public T pop() throws StackException{
       if(isEmpty()){
           throw new StackException("Stack vacio");
       }
       try{
       T elemento = (get(super.size()-1));
       remove(elemento);
       return elemento; 
       }catch(ListException e){
           throw new StackException(e.getMessage());
       }
   
   }
    
   @Override
   public T peek() throws StackException{
       if(isEmpty()){
           throw new StackException("Stack vacio");
       }
       
       try{
           return get(super.size()-1);
       }catch(ListException e){
           throw new StackException(e.getMessage());
       }
    
       
   }
    
   @Override
   public void push(T dato) throws StackException{
       try{
           add(dato);
       }catch(ListException e){
           throw new StackException(e.getMessage());
       }
   }
    
   @Override 
   public int size(){
        return super.size();
    }
    
   @Override
   public void clear(){
       super.clear();
   }
    
    
}
