package demoexamples.shoppingcart;

//Implement a shopping cart system for an online store.
//Use an ArrayList to store the items added to the cart.
//Implement methods to add items to the cart, remove items from the cart,
//calculate the total price of the items in the cart, and display the contents of the cart.

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //write a missing no in given array that starts from 1 and only one no is missing

        Service service=new Service();
//        if (service==null) throw new Exception();
//        else precrep(service);
//        precrep(Optional.ofNullable(service).orElseThrow(new Exception()));
        add(1,2);
        service.getCart();
        int[] arr={1,2,4,5,9};
        System.out.println("misssing numbers:"+missingNumber(arr));
        check();
        char[] parenthesis={'{','}','(',')','{','}'};
        validParenthesis(parenthesis);
    }
    static List<Integer> missingNumber(int[] arr){
        int max= Arrays.stream(arr).max().getAsInt();
        int[] nums=new int[max+1];
        List<Integer> list=new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            nums[arr[i]-1]=1;
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i]==0){
                list.add(i+1);
            }
        }
        return list;
    }

    static  <T extends Number> void add(T a, T b){
        System.out.println("Generic add:"+a.doubleValue()+b.doubleValue());
    }

    static void validParenthesis(char[] arr){
        Map<Character,Character> map=new HashMap<>();
        map.put( ']','[');
        map.put( ')','(');
        map.put( '}','{');
        Deque<Character> stack= new ArrayDeque<>();

        for (int i = 0; i < arr.length; i++) {
            if (!stack.isEmpty()&&stack.peek()==map.get(arr[i])){
                stack.pop();
            }
            else {
                stack.push(arr[i]);
            }
        }
        if (stack.size()==0)System.out.println("valid parenthesis");
        else System.out.println("not valid parenthesis");
    }

    static void check(){

        List<String> list=  new  ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("3");
        for (String integer : list) {
            if (integer.equals("2")) {
                list.remove(integer); //unnaturally this is working
            }
        }
        System.out.println("check"+list);
    }


}