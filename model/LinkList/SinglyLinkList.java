package model.LinkList;

import java.util.Iterator;
import java.util.NoSuchElementException;

import model.Nodes.SinglyNode;

public class SinglyLinkList<E> implements Iterable<E> {
    private SinglyNode<E> head;
    private SinglyNode<E> tail;
    private int size;

    public void add(E e){
        SinglyNode<E> node = new SinglyNode<E>(e);
        size++;
        if (this.tail == null) {
            this.head = this.tail = node;
            return;
        }
        this.tail.setNext(node);
        this.tail = node;
    }

    public void remove(E e){
        if(this.head == null) return;
        SinglyNode<E> node = this.head;
        if(e.equals(this.head.getValue())){
            this.head = this.head.getNext();
            return;
        }
        while(node != null && !node.getNext().getValue().equals(e)){
            node = node.getNext();
        }

        if(node == null) return;
        node.setNext(node.getNext().getNext());
    }

    public E get(int n){
        SinglyNode<E> temp = this.head;
        for(int i = 0; i < n; i++){
            if(temp != null){
                temp = temp.getNext();
            }
        }
        return temp.getValue();
    }

    public int getSize(){return this.size;}

    public E getTail(){return this.tail.getValue();}


    @Override
    public Iterator<E> iterator() {
        return new SinglyListIterator();
    }

    private class SinglyListIterator implements Iterator<E> {
        private SinglyNode<E> current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            E value = current.getValue();
            current = current.getNext();
            return value;
        }
    }

    @Override 
    public String toString(){
        SinglyNode<E> node = this.head;
        StringBuilder sb = new StringBuilder("");
        while(node.getNext() != null){
            sb.append(node.getValue() + "->");
            node = node.getNext();
        }
        sb.append(node.getValue());
        return sb.toString();
    }
}