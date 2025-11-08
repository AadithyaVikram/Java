package codility;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class codility {
    public static void main(String[] args) {
        System.out.println("codility");
    }
    /*
        takes input a integer and return the max distance between two 1's.
         */
    static int gap(Integer in){
        String s=Integer.toBinaryString(in);
        System.out.println(s);
        int temp=0,max=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0' && i==0) temp=-s.length();
            if(s.charAt(i)=='1') {
                if(temp>max) max=temp;
                temp=0;
            }
            else{
                temp++;
            }
        }
        return max;
    }
    /*
        counts the factors of a number
         */
    static int cntFactors(int n){
        int cnt=0;
        for(int i=0;i<Math.sqrt(n);i++){
            if(n%(i+1)==0) cnt=cnt+2;
        }
        return cnt;
    }
    /*
    refer codility example question, returns the max flags placed at hills
     */
    static int flags(int[] arr){
        if(arr.length<3) {
            if(arr.length==2 && arr[0]==arr[1]) return 0;
            return 1;
        }
        List<Integer> list= new ArrayList<>();
        for(int i=1;i<arr.length-1;i++){
            if(i==1 && arr[0]>arr[i]) list.add(0);

            else if(arr[i-1]<arr[i]&&arr[i]>arr[i+1]) {
                list.add(i);
            }
            else if(i==arr.length-2 &&arr[arr.length-1]>arr[i]) list.add(arr.length-1);
        }
        if(list.isEmpty()) return 0;
        if(list.size()==1) return 1;
        System.out.println(list);
        int max=0;
        for(int i=list.size();i>0;i--){
            int flag=0,lastflag=0;
            for(int j=0;j<list.size();j++){
                if(j==0) lastflag=list.getFirst();
                if(list.get(j)-lastflag>=i) {
                    flag++;
                    lastflag=list.get(j);
                }
                if(max<flag) max=flag;
                if(max>i) return max;
            }
        }
        return max;
    }
    /*
    epam codility test 1
     */
    static int steps4(int[] arr){
        int step1=0,step2=0,step3=0,step4=0;
        for (int i = 0; i < arr.length; i++) {
            step1+=Math.abs(arr[i]-1);
            step2+=Math.abs(arr[i]-2);
            step3+=Math.abs(arr[i]-3);
            step4+=Math.abs(arr[i]-4);
        }
        return Math.min(step1, Math.min(step2, Math.min(step3, step4)));
    }

    /*
    epam codility test 2
     */
    static  int stepsN(int[] arr){
        int nsum= arr.length*(arr.length+1)/2;
        return Math.abs(nsum- Arrays.stream(arr).sum());
    }
}
