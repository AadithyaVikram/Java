package demoexamples.shoppingcart;

public class Inheritence {
    public static void main(String[] args) {
        A a =new B();
//        a.method();
        a.staticMethod();



    }
}

class A{
    public A() {
        System.out.println("A constructor");
    }

    void method(){
        System.out.println("A method");
    }
    static void staticMethod(){
        System.out.println("static A");
    }
}

class B extends A{
    public B() {
        System.out.println("B Constructor");
    }

    @Override
    void method() {
        System.out.println("B method");
    }

    static void staticMethod(){
        System.out.println("static B");
    }
}
