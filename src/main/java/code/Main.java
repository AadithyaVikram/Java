package code;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Integer> list =new ArrayList<>(Arrays.asList(6,8,9,3,5,10,1));
        int maxProfit=0;
        for(int i=0;i<list.size()-1;i++){
            for(int j=i+1;j<list.size();j++){
                if(maxProfit<list.get(j)-list.get(i)){
                    maxProfit=list.get(j)-list.get(i);
                }
            }
        }
        System.out.println(maxProfit);
    }
}

