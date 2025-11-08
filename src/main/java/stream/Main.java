package stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


class Employee{
     public String name;
     int id;
     static int count;
     public String getName() {
          return name;
     }

     public int getId() {
          return id;
     }
     public static int greet(){
          return count++;
     }


     public Employee(String name, int id) {
          this.name = name;
          this.id = id;
     }

     @Override
     public String toString() {
          return "stream.Employee{" +
                  "name='" + name + '\'' +
                  ", id=" + id +
                  '}';
     }
}


public class Main  {

     public static void main(String[] args) {
     List<Employee> list=new ArrayList<>();
          System.out.println(Employee.greet());
     Employee employee1=new Employee("Hello", 12);
     Employee employee2=new Employee("Gun",34);
     Employee employee3=new Employee("Gun",324);
          System.out.println(employee1.greet());
          System.out.println(Employee.greet());
          System.out.println(employee1.greet());
     list.add(employee1);list.add(employee2);list.add(employee3);
     System.out.println(list.stream().sorted(Comparator.comparing(Employee::getName).thenComparing(Employee::getId).reversed()).toList());
     String string="find the top three frequently occurring characters";
     Map linkedHashMap=string.replace(" ", "").chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//             .entrySet().stream()
//             .sorted(Map.Entry.<Character,Long>comparingByValue().reversed()).limit(3).collect(Collectors.toList()));
          System.out.println(linkedHashMap);

     String  keyword="how";
     List<String> website=new ArrayList<>();
     website.add("whats up");
     website.add("hows going");
     website.add("hows hows its going");
     website.add("what is the how doing");

          System.out.println(Arrays.stream(string.split(" "))
                  .filter(string1 -> string1.contains(keyword)).count());

          website.stream().forEach(st->System.out.print(Arrays.stream(st.split(" "))
                  .filter(string1 -> string1.contains(keyword)).count()));

          website.stream().sorted(Comparator.comparing((String st) ->  Arrays.stream(st.split(" "))
                  .filter(string1 -> string1.contains(keyword)).count()).reversed()).forEach(System.out::println);
//     website.stream()
//             .sorted(st->Comparator.comparingLong(Arrays.stream(st.split(" "))
//                     .filter(string1 -> string1.contains(keyword)).count()))
//             .collect(Collectors.toList());



     }

}