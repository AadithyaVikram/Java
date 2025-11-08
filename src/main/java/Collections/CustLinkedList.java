package Collections;
class Node<T>{
    T data;
    Node next;
    public Node(){
        this.data=null;
    }
    public Node(T data){
        this.data=data;
    }
}
public class CustLinkedList <T>{
    private Node node;
    private int size=0;
    private Node head;


    public CustLinkedList() {
        this.node =new Node();
        head = node;
    }

    public void add(T ele){
        size++;
        if (node.data==null){
            node.data=ele;
        }
        else {
            Node node = new Node<>(ele);
            this.node.next = node;
            this.node = node;
        }
    }

    public void remove(){
        if (size<=0){
            System.out.println("nothing to remove");
        }
        else if (size==1) {
            node.data = null;
            size--;
        }
        else {
            Node temp = head;
            for (int i = 0; i < size-1; i++) {
                temp = temp.next;
            }
            temp.data=null;
            size--;
        }
    }

    public void remove(int idx){
        if (idx<0 || idx>=size) System.out.println("invalid index");
        if (idx==0) {
            if (size==1) head.data=null;
            else {
                head = head.next;
            }
            size--;
        }
        else if (idx==size-1) remove();
        else {
            Node temp= head;
            for (int i = 0; i < idx-1; i++) {
                temp = temp.next;
            }
            temp.next=temp.next.next;
            size--;
        }
    }
    public Node getHead(){
        Node temp =head;
        return temp;
    }

    public void print(){
        if (size==0) System.out.println("nothing to print");
        Node temp= head;
        while (temp.data!=null){
            System.out.print(temp.data+ " ");
            if (temp.next==null) break;
            temp=temp.next;
        }
        System.out.println();
    }
    public  void reverse(Node nod){
        if (nod!=null){
            reverse(nod.next);
            System.out.print(nod.data+ " ");
        }
    }
}

class RunLL{
    public static void main(String[] args) {
        CustLinkedList<Integer> cust=new CustLinkedList<>();
        cust.add(1);
        cust.add(2);
        cust.add(3);
        cust.add(4);
        cust.add(53);
        cust.add(6);
        cust.print();
        cust.remove(4);
        cust.print();
        cust.reverse(cust.getHead());
    }

}
