package Collections;

import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Predicate;

class Entity<K, V> {
    private K key;
    private V value;
    private Entity next = null;

    public Entity() {
    }

    public Entity(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public Entity getNext() {
        return next;
    }

    public void setNext(Entity next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return "Entity{" +
                "key=" + key +
                ", value=" + value +
//                ", next=" + next +
                "} ";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entity<?, ?> entity = (Entity<?, ?>) o;
        return Objects.equals(key, entity.key) && Objects.equals(value, entity.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key);
    }
}

class HashMapImpl {
    Entity[] array;

    public HashMapImpl() {
        array = new Entity[16];
    }

    public HashMapImpl(int size) {
        array = new Entity[size];
    }

    public void add(Object key, Object value) {
        int idx;
        boolean existing = false;
        Entity entity = new Entity<>(key, value);
        if (key == null) idx = 0;
        else {
            idx = entity.hashCode() % array.length;
        }
//        System.out.println(idx);
        if (array[idx] == null) array[idx] = entity;
        else {
            Entity temp = array[idx];
            while (temp.getNext() != null) {
                if (temp.getKey() == key) {
                    existing = true;
                    temp.setValue(value);
                    break;
                } else {
                    temp = temp.getNext();
                }
            }
            if (!existing) {
                if (temp.getKey() != key) temp.setNext(entity);
                else temp.setValue(value);
            }
        }
    }

    public void remove(Object key, Object value) {
        Entity temp = new Entity<>(key, value);
        int idx = temp.hashCode() % array.length;
        if (array[idx] != null) {
            Entity head = array[idx];
            if (head.getNext()==null&&head.equals(temp)) array[idx] = null;
            if (head.getNext()!=null&&head.equals(temp)) array[idx]= array[idx].getNext();
            while (head.getNext() != null) {
                if (head.getNext().equals(temp)) {
                    if (head.getNext().getNext()!=null) head.setNext(head.getNext().getNext());
                    else head.setNext(null);
                    break;
                }
                head=head.getNext();
            }
            System.out.println();
        } else {
            System.out.println("nothing to do");
        }
    }

    public void print() {
        for (int i = 0; i < array.length; i++) {
            System.out.print(i + ": ");
            if (array[i] != null) {
                Entity temp = array[i];
                System.out.print(temp);
                while (temp.getNext() != null) {
                    temp = temp.getNext();
                    System.out.print(temp);
                }
            }
            System.out.println();

        }
    }
}

public class CustHashMap {
    public static void main(String[] args) {

        HashMapImpl hashMap = new HashMapImpl(4);
        hashMap.add(1,2);
        hashMap.add(2,3);
        hashMap.add(11,3);
        hashMap.add(3,3);
        hashMap.add(4,3);
        hashMap.add(5,5);
        hashMap.add(6,6);
        hashMap.add(7,7);
        hashMap.add(8,8);
        hashMap.add(9,9);
        hashMap.print();
        System.out.println("--------------------------");
        hashMap.remove(1,2);
        hashMap.remove(3,3);
        hashMap.print();
    }
}
