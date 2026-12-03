package model;
import model.Nodes.SinglyNode;

public class Stack<E>{
    private SinglyNode<E> head;
    private int size;

    public void push(E e){
        this.size++;
        SinglyNode<E> node = new SinglyNode<E>(e);
        if (this.head == null) this.head = node;
        node.setNext(this.head);
        this.head = node;
    }

    public E pop(){
        if(this.head == null) return null;
        this.size--;
        E temp = this.head.getValue();
        this.head = this.head.getNext();
        return temp;
    }

    public E peek(){
        if (this.head == null)return null;
        return this.head.getValue();
    }

    public boolean isEmpty(){return this.head == null;}
}