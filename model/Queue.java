package model;

import model.Nodes.SinglyNode;

public class Queue<E>{
    private SinglyNode<E> head;
    private SinglyNode<E> tail;
    private int size;

    public void enqueue(E e){
        SinglyNode<E> node = new SinglyNode<E>(e);
        this.size++;
        if (this.head == null) this.head = this.tail = node;
        this.tail.setNext(node);
        this.tail = node;
    }

    public E dequeue(E e){
        if (this.head == null) return null;
        this.size--;
        E temp = this.head.getValue();
        this.head.setNext(this.head.getNext());
        return temp;
    }

    public E front(){
        if (this.head == null) return null;
        return this.head.getValue();
    }

    public boolean isEmpty(){return this.head == null;}
}