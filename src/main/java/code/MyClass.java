package code;

public class MyClass implements Comparable {
    MyClass(int a) {
        System.out.println("my class cponst");
    }

    void show() {
        System.out.println("Myclass show");
    }

    @Override
    public int compareTo(Object o) {
        return 0;
    }
}

class SubClass extends MyClass {
    SubClass(int a) {
        super(a);
    }

    void show() {
        System.out.println("Subclass show");
    }

    public static void main(String[] args) {
//         MyClass c=new Myclass();
//         SubClass subClass= new SubClass();
//         subClass.show();

    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
