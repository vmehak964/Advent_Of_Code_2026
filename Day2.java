/* PART 1 SOLUTION
import java.util.*;
import java.io.*;

public class Day2 {
    public static void main(String[] args) throws FileNotFoundException {
        String colors = "roygbv";
        int n = colors.length();
        Scanner sc = new Scanner(new File("input2.txt"));
        String s = sc.next();   
        sc.close();
        
        int i = 0;
        long total = 0;
        
        for (char c : s.toCharArray()) {
            int target = colors.indexOf(c);
            int distance = (target - i + n) % n;
            if (distance == 0) distance = n;
            total += distance;
            i = target;
        }
        System.out.println(total);
    }
}
*/

// PART 2 SOLUTION

import java.util.*;
import java.io.*;

public class Day2 {
    public static void main(String[] args) throws FileNotFoundException {
        String colors = "roygbv";
        String order = "rvbgyo";
        int n = colors.length();

        // Read input from file
        Scanner sc = new Scanner(new File("input2.txt"));
        String s = sc.next();   
        sc.close();

        // Count occurrences of each character in the input string
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        
        // Rearranged input string based on the order of sorted colors

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < order.length(); i++) {
            char c = order.charAt(i);
            int cnt = map.getOrDefault(c, 0);
            for (int j = 0; j < cnt; j++) {
                sb.append(c);
            }
        }

        // Calculate the total distance based on the rearranged string
        int i = 0;
        long total = 0;
        
        for (char c : sb.toString().toCharArray()) {
            int target = colors.indexOf(c);
            int distance = (target - i + n) % n;
            if (distance == 0) distance = n;
            total += distance;
            i = target;
        }
        System.out.println(total);
    }
}
