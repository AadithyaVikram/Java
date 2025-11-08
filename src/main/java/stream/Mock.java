package stream;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Mock {
    public static void main(String[] args) {
        System.out.println(removeDuplicates("aadccb"));
        System.out.println(freqSortAdv("aadccb"));
        System.out.println(firstRepeatEle("qilkjiok"));
        System.out.println(LongestWord("asdfad adf sdfdsdfsf"));
        System.out.println(secondHighestLength("asdfad adf sdfdsdfsf"));
        System.out.println(noOfvowels("asdfad adf sdfdsdfsf"));
        add(2, 3.0);
    }
    static String removeDuplicates(String str){
        return str.chars().mapToObj(c->String.valueOf((char) c)).distinct().collect(Collectors.joining());
    }
    static String freqSortAdv(String str){
        Map<Character,Long> map =str.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        Comparator<Character> comparator= (o1, o2) -> {
            if (map.get(o1)<map.get(o2)){
                return -1;
            }
            else if (map.get(o1)==map.get(o2)){
                if (o1<o2) return -1;
                else return 1;
            }
            else return 1;
        };

        List<Character> list=str.chars().mapToObj(c->(char) c)
                .sorted(comparator)
                .toList();
        return list.stream().map(String::valueOf).collect(Collectors.joining());
    }

     static Character firstRepeatEle(String str){
         return str.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(entry->entry.getValue()>1).limit(1).findFirst().get().getKey();
    }

    static String LongestWord(String str){
        return Arrays.stream(str.split(" ")).max(Comparator.comparing(String::length)).get();
    }
    static int secondHighestLength(String str){
        return Arrays.stream(str.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get().length();
    }
    static Map<String, Long> noOfvowels(String str){
        List<Character> vowels=Arrays.asList('a', 'e', 'i', 'o', 'u');
        return Arrays.stream(str.split(" ")).collect(Collectors.toMap(Function.identity(), word->word.chars().mapToObj(c->(char) c).filter(vowels::contains).count()));
    }
    static <T extends Number> void add(T a, T b){
//        Integer integer = a instanceof Integer ? ((Integer) a) : null;
//        BigDecimal bigDecimal=new BigDecimal("5.0");
//        bigDecimal=bigDecimal.add(bigDecimal);
//        System.out.println(bigDecimal);
        System.out.println(a.doubleValue()+b.doubleValue());
    }

}
