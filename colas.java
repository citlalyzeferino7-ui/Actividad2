
import com.sun.jdi.Value;
import java.awt.Color;
import javax.xml.namespace.QName;

class Node{
    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }

}
class Queue{
    Node front; //INICIO DE COLA
    Node rear;  // FINAL DE LA COLA

    public Queue(){
        this.front = null;
        this.rear = null;
    }
    //AGREGA UN ELEMENTO AL FINAL D LA COLA(enqueue/ Push)
    public void enqueue(int data){
        Node newNode = new Node(data);
        if (rear == null){
            front = rear = newNode;
            return;
        }
        rear.next = newNode; //ENLAZAR EL NUEVO NODO AL FINAL
        rear = newNode; //MOVER REAR AL NUEVO NODE
    }
    //ELIMINA
    public int dequeue(){
        if (front == null){
            System.out.println("La cola esta vacia");
            return -1;
        }
        int Value = front.data;
        front = front.next;
        if (front == null){
            rear = null;
        }
        return  Value;
    }

    public int peek(){
        if (front == null){
         System.out.println("La cola esta vacia");
         return -1;
        }
        return front.data;
    }
    public void display(){
        if(front == null){
          System.out.println("La cola esta vacia");
        return;
        }
        Node temp = front;
        System.out.println("cola:  ");
        while(temp != null){
            System.out.println(temp.data + "->");
            temp =temp.next;
        }
        System.out.println("null");

    }

}
public class Main2{

public static void main(String[] args) {
    Queue cola = new Queue();//CREAR COLA
    //AGREGA A LA COLA
    cola.enqueue(10);
    cola.enqueue(20);
    cola.enqueue(30);
    cola.display();//Mostrar cola
    System.out.println("Elemento eleiminado" + cola.dequeue());
    cola.display();

    System.out.println("primer elemento: " + cola.peek());
    cola.dequeue();
    cola.dequeue();
    cola.display();
    
}
}