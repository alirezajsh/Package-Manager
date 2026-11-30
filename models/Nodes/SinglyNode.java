package models.Nodes;

public class SinglyNode<E>{
    private E value;
    private SinglyNode<E> next;

    public SinglyNode(E value) {
        this.value = value;
    }

    // SETTER && GETTER
    public SinglyNode getNext(){return this.next;}
    public E getValue(){return this.value;}
    public void setValue(E val){this.value = val;}
    public void setNext(SinglyNode next){this.next = next;}
}