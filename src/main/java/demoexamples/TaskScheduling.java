package demoexamples;

import java.util.*;

public class TaskScheduling {
    public static void main(String[] args) {
        Integer machine=2;
        List<Integer> tasks=new ArrayList<>(Arrays.asList(2, 3, 5, 7, 1));
        List<Integer> sortTasks=tasks.stream().sorted(Comparator.reverseOrder()).toList();
        PriorityQueue<Integer> machineLoads=new PriorityQueue<>();
        for (int i=0;i<machine;i++){
            machineLoads.add(0);
        }

        for (Integer load:sortTasks){
            Integer preload=machineLoads.poll();
            if (preload!=null) machineLoads.add(preload+load);
        }

        System.out.println(machineLoads.stream().max(Integer::compareTo));




    }
}
