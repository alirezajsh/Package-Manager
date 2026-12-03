package model.LinkList;

import model.Nodes.SinglyNode;

public class SinglyLinkList<E>{
    private SinglyNode<E> head;
    private SinglyNode<E> tail;
    private int size;

    public void add(E e){
        SinglyNode<E> node = new SinglyNode<E>(e);
        size++;
        if (this.tail == null) this.head = this.tail = node;
        this.tail.setNext(node);
        this.tail = node;
    }

    public void remove(E e){
        SinglyNode<E> node = this.head;
        if(e.equals(this.head.getValue())){
            this.head = this.head.getNext();
            return ;
        }
        while(!node.getNext().getValue().equals(e)){
            node = node.getNext();
        }

        node.setNext(node.getNext().getNext());
    }

    public E get(int n){
        SinglyNode<E> temp = this.head;
        for(int i = 0;i < n;i++){
            if(temp != null){
                temp = temp.getNext();
            }
        }
        return temp.getValue();
    }

    public int getSize(){return this.size;}
}