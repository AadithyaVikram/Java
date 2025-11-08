package Collections;

import java.util.Arrays;

public class CustArrayList <T> {
    private Object[] array;
    private int lastIndex=-1;
    public CustArrayList(){
        array=new Object[10];
    }
    public CustArrayList(int size) {
        array = new Object[size];
    }
    public void add(T ele){
        if (lastIndex+1==array.length){
            array= Arrays.copyOf(array, array.length+array.length/2);
        }
        lastIndex++;
        array[lastIndex]=ele;
    }
    public void remove(){
        if (lastIndex>-1){
            lastIndex--;
        }
        else {
            System.out.println("nothing to delete");
        }
    }
    public void remove(int idx){
        if (lastIndex<0 || lastIndex<idx){
            System.out.println("invalid index");
        }
        else {
            for (int i = idx; i <lastIndex; i++) {
                array[i]=array[i+1];
            }
            lastIndex--;
        }
    }
    public T  get(int idx){
        if (idx<0 || idx>=array.length) return null;
        return (T) array[idx];
    }
    public void print(){
        if (lastIndex==-1) System.out.println("Nothing to print");
        else {
            for (int i = 0; i < lastIndex+1; i++) {
                System.out.print(array[i]+" ");
            }
            System.out.println();
        }
    }

    public void size() {
        System.out.println(array.length+" "+(lastIndex+1));
    }
}

class Run{
    public static void main(String[] args) {
        CustArrayList<String> custArrayList=new CustArrayList<>();
        custArrayList.add("asdf");
        custArrayList.add("2");
        custArrayList.add("3");
        custArrayList.add("4");
        custArrayList.add("4");
        System.out.println(custArrayList.get(1));
        custArrayList.remove();
        custArrayList.remove(3);
        custArrayList.size();
        custArrayList.print();

    }
}
