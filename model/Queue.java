package model;

import model.Nodes.SinglyNode;

public class Queue<E>{
    private SinglyNode<E> head;
    private SinglyNode<E> tail;
    private int size;

    public void enqueue(E e){
        SinglyNode<E> node = new SinglyNode<E>(e);
        this.size++;
        if (this.head == null){ 
            this.head = this.tail = node;
            return ;
        }
        this.tail.setNext(node);
        this.tail = node;
    }

    public E dequeue(){
        if (this.head == null) return null;
        this.size--;
        E temp = this.head.getValue();
        this.head = this.head.getNext();
        if(this.head == null) this.tail = null;
        return temp;
    }

    public int getSize(){
        return this.size;
    }

    public E front(){
        if (this.head == null) return null;
        return this.head.getValue();
    }

    public boolean isEmpty(){return this.head == null;}

    public String toString(){
        SinglyNode<E> node = this.head;
        StringBuilder sb = new StringBuilder("");
        while(node != null){
            sb.append(node.getValue());
            node = node.getNext();
        }
        if(sb.toString().equals("")) return "Queue is Empty";
        return sb.toString();

    }

    
}