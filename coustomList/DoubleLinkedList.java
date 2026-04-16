package coustomList;

import java.util.List;

public class DoubleLinkedList<T> {
    private LinkedListNode<T> head;
    private LinkedListNode<T> tail;
    private int size;

    public DoubleLinkedList(){
        this.head = null;
        this.tail = null;
    }

    public int getSize() {
        return size;
    }

    public LinkedListNode<T> add(T value){
        LinkedListNode<T> newNode = new LinkedListNode<>(value);
        newNode.prev = null;
        if(this.head == null && this.tail == null){
            this.tail = newNode;
            this.tail.next = null;
        } else if (this.head != null) {
            this.head.prev = newNode;
            newNode.next = this.head;
        }
        this.head = newNode;
        size++;
        return this.head;
    }

    private void deleteNode(LinkedListNode<T> node){
        if(node == null){ return ;}
        // if node is not head
        if(node.prev != null){
            node.prev.next = node.next;
        }else{
            head = node.next;
        }
        // if node is not tail
        if(node.next != null){
            node.next.prev = node.prev;
        }else{
            tail = node.prev;
        }

        node.prev = null;
        node.next = null;
        size--;
    }

    public LinkedListNode<T> removeAndUpdateNodeToFront(LinkedListNode<T> node, T newValue){
        if(node.isEmpty()){
            return new LinkedListNode<T>(newValue);
        }
        deleteNode(node);
        add(newValue);
        return head;

    }

    public LinkedListNode<T> moveToFront(LinkedListNode<T> node){
      // check is current node is equals to head then return head as it is
        if(this.head == node){
            return this.head;
        }
        // if node is tail
       if(node.next == null){
           this.tail = node.prev;
           node.prev.next = null;
       }else{ // if node is other than tail and head
           node.prev.next = node.next;
           node.next.prev = node.prev;
       }
       // logic to assign current node to head
       node.prev = null;
       node.next = this.head;
       this.head = node;
       node.next.prev = node;
       return  this.head;
    }

    public void clear(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public T removeLastElement(){
        T value = this.tail.getElement();
        deleteNode(this.tail);
        return value;
    }
}
