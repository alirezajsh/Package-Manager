package models.Nodes;

public class DoublyNode<E>{
    private E value;
    private DoublyNode<E> next;
    private DoublyNode<E> prev;

    public DoublyNode(E val){
        this.value = val;
    }

    // GETTER & SETTER
    public DoublyNode<E> getNext(){return this.next;}
    public DoublyNode<E> getPrev(){return this.prev;}
    public E getValue(){return this.value;}
    public void setValue(E val){this.value = val;}
    public void setNext(DoublyNode<E> next){this.next = next;}
    public void setPrev(DoublyNode<E> prev){this.prev = prev;}


}