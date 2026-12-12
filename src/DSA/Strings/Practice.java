package DSA.Strings;

import java.util.*;

public class Practice {
    public static void main(String[] args) {
//        System.out.println(snrChar("aaabbcddefggh", 4));
//        System.out.println(isOdd(17));
//        printEvenLenWords("This is java programming language");
        System.out.println(validIP("192.168.1.100"));
    }
    public static boolean validIP(String s){
        String[] octets = s.split("\\.", -1);

        System.out.println(Arrays.toString(octets));
        if(octets.length != 4) return false;

        boolean flag = false;

        for(String octet : octets){
            if(Integer.parseInt(octet) >= 0 && Integer.parseInt(octet) <= 255){
                flag = true;
            } else {
                flag = false;
                break;
            }
        }

        return  flag;
    }

    public static boolean isOdd(long n){
        return (n&1)==1;
    }

    public static void printEvenLenWords(String s){
        String[] words = s.trim().split("\\s+");

        for(int i = 0; i < words.length; i++){
            if((words[i].length()&1) == 0) System.out.println(words[i]);
        }
    }

//        Second non-repeating character
    public static Character snrChar(String s, int k){
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            Character key = entry.getKey();
            Integer val = entry.getValue();

            if(val == 1){
                set.add(key);
            }
        }

        if(set.size() < k || set.size() == 0) return '0';

        int count = 0;
        Character ans = '0';

        for(Character c : set){
            if(count == k-1) {
                ans = c;
                return ans;
            } else {
                count++;
            }
        }
        return ans;
    }
}
