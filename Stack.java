/**
 * Implements a generic stack.  
 * 
 * @author Alex harriman
 * @version 12/7/2026
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    public void push (E element){
        head = new Node<E>(element, head);
    }
    
    public E pop(){
        if (head == null){
            throw new java.util.EmptyStackException();
        }
        E value = head.value;
        head = head.next;
        return value;
        
    }
    public E peek(){
        if(head == null){
            return null;
        }
        return head.value;
    }
    public boolean isEmpty(){
        return head == null;
    }
    public void clear(){
        head = null;
    }
    public int search(Object obj){
        Node<E> finger = head;
        int position = 1;
        while (finger != null){
            if (finger.value == null ? obj == null : finger.value.equals(obj)){
                return position;
            }
            finger = finger.next;
            position++;
        }
        return -1;
    }
    public String toString(){
        String result = "";
        Node<E> finger = head;
        while (finger != null){
            if(!result.equals("")){
                result += " ";
            }
            result += finger.value;
            finger = finger.next;
        }
        return result;
            }
        }

