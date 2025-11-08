package stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamDemo {
    private static String apply(Player player) {
        return player.name;
    }

    private static enum PlayerType {
        BATTER, BALLER, ALL_ROUNDER
    }

    private static class Player {
        String name;
        int age;
        PlayerType playerType;
        int salary;

        Player(String name, int age, PlayerType playerType, int salary) {
            this.name = name;
            this.age = age;
            this.playerType = playerType;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "Player{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", playerType=" + playerType +
                    ", salary=" + salary +
                    '}';
        }
    }


    public static void main(String[] args) {

        List<Player> players = List.of(
                new Player("Rohit Sharma", 38, PlayerType.BATTER, 10000),
                new Player("Shubhman Gill", 25, PlayerType.BATTER, 1000),
                new Player("Virat Kohli", 37, PlayerType.BATTER, 10000),
                new Player("Surya Kumar Yadav", 32, PlayerType.BATTER, 9000),
                new Player("Rishab Pant", 25, PlayerType.BATTER, 6000),
                new Player("Hardik Pandaya", 34, PlayerType.ALL_ROUNDER, 7000),
                new Player("Ravindra Jadeja", 35, PlayerType.ALL_ROUNDER, 8000),
                new Player("Ravichandran Ashwin", 38, PlayerType.BATTER, 7500),
                new Player("Arshdeep Singh", 27, PlayerType.BATTER, 7000),
                new Player("Mohommad Shami", 38, PlayerType.BATTER, 8000),
                new Player("Jaspreet Bumrah", 38, PlayerType.BATTER, 9000)
        );
        String input = "the quick brown fox jumps right over the little lazy dog little";

        LinkedHashMap<String ,Long> str=Arrays.stream(input.split(" ")).sorted(Comparator.comparing(String::length).reversed())
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        //Increase all players salary with 500 and then return only names of players into a new List
        System.out.println(str);
    }
}
