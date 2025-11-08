package code;


//public class code.Demo {
//
//    void print() {
//        System.out.println("Hello");
//    }
//
//    void print(String input) {
//        System.out.println(input);
//    }
//
//    void print(int value) {
//        System.out.println(value);
//    }
//
//    public static void main(String[] args) {
//        code.Demo demo = new code.Demo();
//        demo.print();
//        demo.print("Good");
//        demo.print(123);
//    }
//}


class A {
    void m1(A a) {
        System.out.println("m1 method in class code.A");
    }
}

class B extends A {
    public   void m1(A a) {
        System.out.println("m1 method in class code.B");
    }
}

public class Demo {
    public static void main(String[] args) {
        A a1= new A();
        a1.m1(a1);

        A a = new B();
        a.m1(a);            //code.A
        a.m1(new B());      //code.A
        B b = new B();
        b.m1(null);      //code.B
        a = b;
        a.m1(null);     //code.A
        a.m1(new A());      //code.A
    }
}

