package design.creational;


class Singleton implements Cloneable{
    private static Singleton singleton;//=new Singleton(); is eager instantiation

    private Singleton(){
        if (singleton!=null){
            throw new IllegalArgumentException();
        }
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();// return singleton for shallow copy
    }

    public static synchronized Singleton getInstance(){
        if (singleton == null) {
            synchronized (Singleton.class){
                if (singleton==null){
                    singleton=new Singleton();
                }
            }

        }
        return singleton;
    }
}


public class SingletonDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        Singleton singleton1= Singleton.getInstance();
        Singleton singleton2= singleton1.getInstance();
        System.out.println(singleton2);
        System.out.println(singleton1);
    }


}
