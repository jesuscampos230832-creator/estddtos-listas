/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import interfaces.IQueue;
import excepciones.QueueException;
import excepciones.ListException;
/**
 *
 * @author jdani
 */
public class ArrayListQueue<T> extends ArrayList<T> implements IQueue<T> {
    
    public ArrayListQueue(){
            super();
            }
    
    @Override
    public void enqueue(T dato) throws QueueException{
        try{
            add(dato);
        }catch(ListException e){
            throw new QueueException(e.getMessage());
        }  
    }
    
   @Override
   public T dequeue() throws QueueException{
       if(super.isEmpty()){
           throw new QueueException("Lista vacía");
       }
       
       try{
       T elemento = super.get(0);
       super.remove(elemento);
       return elemento;
       }catch(ListException e){
           throw new QueueException(e.getMessage());
       }
   }

  @Override
   public T peek() throws QueueException{
      if(super.isEmpty()){
          throw new QueueException("Lista vacia");
      }
  
      try{
        return super.get(0);
      }catch(ListException e){
          throw new QueueException(e.getMessage());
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
