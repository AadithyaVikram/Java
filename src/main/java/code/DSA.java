package code;

import java.util.*;

public class DSA {
    public static void main(String[] args) {
//        System.out.println(form( "3[a]2[bc]"));
//        int ar1[] = {1, 2, 3, 78,90, 91};
//        int ar2[] = {3, 4, 78, 90};
//        int ar3[] = {3,4,90};
//        common(ar1,ar2,ar3);
//        extracted();
//        String str="damam";
//        int p1=0,p2=str.length();
//        while (str.charAt(p1)<str.charAt(p2)){
//
//        }
//        doctors();

//        System.out.println(longestUniqSubstring("aabcddabcdeccc"));
        System.out.println(longestUniqSubstring("aab"));
    }
    static String form(String input){

        int digit=0;
        String output="";
        String temp="";
        for(char c:input.toCharArray()){
            if (c>='0' && c<='9') {
                digit = c-'0';
            }
            else if (c==']'){
                for (int i = 0; i < digit; i++) {
                    output+=temp;
                }
                temp="";
            }
            else {
                if (c!='[')temp+=c;
            }
        }
        return output;
    }
    static String form1(String input){
return null;
    }
    private static void extracted() {
        int[] arr={1,0,-2,0,0,5,6};

        for (int k = arr.length - 1; k >= 0; k--) {
                if (arr[k]==0){
                    int i=k-1;
                    while (i>=0){
                        if (arr[i]!=0){
                            arr[k]=arr[i];
                            arr[i]=0;break;
                        }
                        i--;
                    }
                }
        }
        for (int k = 0; k < arr.length; k++) {
            System.out.print(arr[k]);
        }
    }
    static void common(int[] arr1,int[] arr2){
        int p1=0,p2=0;
        while (p1<arr1.length && p2<arr2.length){
            if (arr2[p2]==arr1[p1]) {
                System.out.println(arr1[p1]);
                p1++;
                p2++;
            }
            else if (arr2[p2]>arr1[p1]) p1++;
            else {
                p2++;
            }

        }
    }
    static void common(int[] arr1,int[] arr2,int[] arr3){
        int p1=0,p2=0,p3=0;
        while (p1<arr1.length && p2<arr2.length && p3<arr3.length){
            if (arr2[p2]==arr1[p1] && arr1[p1]==arr3[p3]) {
                System.out.println("common:"+arr1[p1]);
                p1++;
                p2++;
                p3++;
            }
            else if (arr2[p2]>=arr1[p1] && arr3[p3]>=arr1[p1]) {
                p1++;
            }
            else if (arr2[p2]<=arr1[p1] && arr2[p2]<=arr3[p3]){
                p2++;
            }
            else {
                p3++;
            }

        }
    }
    static void doctors(){
        int[][] array = {
                {1, 2, 3, 4},    // Row 1
                {5, 6, 7, 4},    // Row 2
                {6, 1, 3, 4}  // Row 3
        };
        Map<Integer, Integer> map=new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            List<Integer>temp=Arrays.stream(array[i]).mapToObj(Integer::valueOf).distinct().toList();
            for (Integer in:temp){
                map.put(in,map.getOrDefault(in, 0)+1);
            }

        }
        int cnt=0;
        for (Integer integer:map.values()){
            if (integer>1) cnt++;
        }
        System.out.println("docter:"+cnt);
    }
    static String longestUniqSubstring(String str){
        HashMap<Character,Integer> map=new HashMap<>();
        int i=0,j=1;
        String ans= String.valueOf(str.charAt(i));
        map.put(str.charAt(i), i);
        while (j<str.length()){
            if (map.get(str.charAt(j))!=null){
                if (ans.length()<j-i) {
                    ans = str.substring(i, j);
                }
                i=Math.max(i, map.get(str.charAt(j))+1);
                map.put(str.charAt(j), j);
            }
            else {
                map.put(str.charAt(j), j);
            }
            j++;
        }
        if (str.substring(i,j).length()>ans.length()) return str.substring(i,j);
        return ans;
    }

}
