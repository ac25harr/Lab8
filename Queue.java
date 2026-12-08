/**
 * Implements a generic queue.
 * 
 * @author Alex Harriman
 * @version 12/7/2026
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }

    public void enqueue (E element){
        Node <E> newNode = new Node<E>(element, null);
        if (head == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;

        }
    }

    public E getFront(){
        if (head == null){
            return null;
        }
        return head.value;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public void clear(){
        head = null;
        tail = null;
    }

    public E dequeue(){
        if (head == null){
            return null;
        }
        E value = head.value;
        head = head.next;
        if(head == null){
            tail = null;
        }
        else{
            head.previous = null;
        }
        return value;
    }
    public String toString(){
        String result = "";
        Node<E> finger = head;
        while(finger != null){
            if(!result.equals("")){
                result += " ";
            }
            result += finger.value;
            finger = finger.next;
        }
        return result;
    }
}
