/**
 * Implements a generic stack.  
 * 
 * @author (names)
 * @version (date)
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
    
    }

