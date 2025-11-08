package Collections;

import java.util.Stack;
public class CustQueue<T>{
    private Stack<T> stack1 =new Stack<>();
    private Stack<T>stack2=new Stack<>();
    public void add(T ele){
        while (!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        stack1.push(ele);
        while (!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
    }
    public void remove(){
        stack1.pop();
    }
    public void print(){
        System.out.println(stack1);
    }
}

class CustQueueArray<T> {
    private Object[] queue;
    private int front =0;
    private int rear=-1;
    public CustQueueArray(){
        queue=new Object[16];
    }
    public CustQueueArray(int size){
        queue=new Object[size];
    }
    public void add(T ele){
        rear++;
        queue[rear]=ele;
    }
    public void remove(){
        for (int i = front; i < rear; i++) {
            queue[i]=queue[i+1];
        }
        queue[rear--]=null;
    }
    public void print(){
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i]+ " ");
        }
        System.out.println();
    }

}


class RunQ{
    public static void main(String[] args) {
        CustQueue<Integer> custQueue=new CustQueue<>();
        custQueue.add(1);
        custQueue.add(2);
        custQueue.add(3);
        custQueue.add(4);
        custQueue.print();
        custQueue.remove();
        custQueue.print();
        custQueue.add(5);
        custQueue.print();
        System.out.println("-----------------------------");
        CustQueueArray<Integer> custQueueArray=new CustQueueArray<>();
        custQueueArray.add(1);
        custQueueArray.add(2);
        custQueueArray.print();
        custQueueArray.remove();
        custQueueArray.add(5);
        custQueueArray.print();
    }
}
