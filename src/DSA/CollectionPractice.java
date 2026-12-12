package DSA;

import java.util.*;

public class CollectionPractice {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println(checkDup());
    }
//    check duplicates in list
    public static boolean checkDup(){
        int n = sc.nextInt();

        List<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            list.add(sc.nextInt());
        }

        Set<Integer> seen = new HashSet<>();
        seen.addAll(list);

//        store unique values in list
        List<Integer> ans = new ArrayList<>();
        ans.addAll(seen);

        System.out.println(seen + " " + list);
        System.out.println(ans);
        return !(seen.size()==list.size());
    }

//    remove element from specific index
    public static void remsIdx(){
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(30);
        list.add(20);
        list.add(40);
        list.add(50);

        int tidx = 1;
        int i = 0;

        for(Integer idx : list){
            if(i == tidx) list.remove(i);
            else i++;
        }

        System.out.println(list);
    }
}
