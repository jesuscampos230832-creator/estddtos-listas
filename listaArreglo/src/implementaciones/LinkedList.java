/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;
import interfaces.IList;
import excepciones.ListException;
/**
 *
 * @author jdani
 */
public class LinkedList<T> implements IList<T> {
         
    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node head;
    private int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    @Override
public int indexOf(T o) {

    Node current = head;
    int index = 0;

    while (current != null) {
        if (current.data.equals(o)) {
            return index;
        }
        current = current.next;
        index++;
    }

    return -1;
}

@Override
public void set(T o, int i) throws ListException {

    if (isEmpty()) {
        throw new ListException("Lista vacía");
    }

    if (i < 0 || i >= size) {
        throw new ListException("Índice fuera de rango");
    }

    Node current = head;

    for (int j = 0; j < i; j++) {
        current = current.next;
    }

    current.data = o;
}

@Override
public boolean remove(T o) throws ListException {

    if (isEmpty()) {
        throw new ListException("Lista vacía");
    }

    if (head.data.equals(o)) {
        head = head.next;
        size--;
        return true;
    }

    Node current = head;

    while (current.next != null) {
        if (current.next.data.equals(o)) {
            current.next = current.next.next;
            size--;
            return true;
        }
        current = current.next;
    }

    return false;
}

@Override
public void clear() {
    head = null;
    size = 0;
}
 
@Override
public int size() {
    return size;
}

@Override
public boolean isEmpty(){
    return size == 0; 
}

@Override
public T get(int i) throws ListException {

    if (isEmpty()) {
        throw new ListException("Lista vacía");
    }

    if (i < 0 || i >= size) {
        throw new ListException("Índice fuera de rango");
    }

    Node current = head;

    for (int j = 0; j < i; j++) {
        current = current.next;
    }

    return current.data;
}

    @Override
public void add(T o) throws ListException {

    Node newNode = new Node(o);

    if (isEmpty()) {
        head = newNode;
    } else {
        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    size++;
}


}
