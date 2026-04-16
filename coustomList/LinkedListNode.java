package coustomList;




public class LinkedListNode<T> {
    protected LinkedListNode<T> prev = null;
    protected LinkedListNode<T> next = null;
    private T element;

    public LinkedListNode(T element){
        this.element = element;
        this.prev = this;
        this.next = this;
    }

    public T getElement() {
        return element;
    }

    public boolean isEmpty(){
       return (prev == null && next == null);
    }
}
