package stream;

import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;



public class Try {
    public static void main(String... args){
        String str="racecar";
        System.out.println(IntStream.range(0, str.length()).noneMatch(x->str.charAt(x)!=str.charAt(str.length()-x-1)));
        String string=Stream.of(str.split("")).sorted(Comparator.reverseOrder()).collect(Collectors.joining());
        System.out.println(string);
    }


}
