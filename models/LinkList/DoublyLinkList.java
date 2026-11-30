package models.LinkList;

import models.Nodes.DoublyNode;

public class DoublyLinkList<E>{
    private DoublyNode<E> head;
    private DoublyNode<E> tail;
    private int size;

    public void add(E value){
        DoublyNode<E> node = new DoublyNode(value);
        if(this.head == null) this.head = this.tail = node;
        tail.setNext(node);
        node.setPrev(tail);
        this.tail = node;
    }

    public E remove(E e){
        DoublyNode<E> node = this.head;
        while(!node.getValue().equals(e)){
            node = node.getNext();
        }
        node.getPrev().setNext(node.getNext());
        node.getNext().setPrev(node.getPrev());
        return node.getValue();
    }

    public E get(int index){
        DoublyNode<E> node = this.head;
        for (int i = 0;i < index;i++){
            node = node.getNext();
        }

        return node.getValue();
    }

    public boolean isExist(E e){
        DoublyNode<E> node = this.head;
        while (node != null){
            if(node.getValue().equals(e)) return true;
            node = node.getNext();
        }
        return false;
    }
}