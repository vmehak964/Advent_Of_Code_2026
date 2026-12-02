/* PART 1 SOLUTION
import java.util.*;
import java.io.*;

public class Day1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("input1.txt"));

        // Count occurrences of each ID
        HashMap<Integer, Integer> map = new HashMap<>();
        while (sc.hasNextInt()) {
            int id = sc.nextInt();
            map.put(id, map.getOrDefault(id, 0) + 1);
        }
        sc.close();

        long total = 1;

        // most common 3 IDs
        for (int k = 0; k < 3; k++) {
            int bestId = -1;
            int bestCount = 0;

            for (int id : map.keySet()) {
                if (map.get(id) > bestCount) {
                    bestCount = map.get(id);
                    bestId = id;
                }
            }
            total *= bestId;
            map.remove(bestId);
        }
        System.out.println(total);
    }
}
*/

// PART 2 SOLUTION

import java.util.*;
import java.io.*;

public class Day1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("input1.txt"));

        // Count occurrences of each ID
        HashMap<Integer, Integer> map = new HashMap<>();
        while (sc.hasNextInt()) {
            int id = sc.nextInt();
            map.put(id, map.getOrDefault(id, 0) + 1);
        }
        sc.close();

        long total = 1;

        // Pick the least common ID three times
        for (int k = 0; k < 3; k++) {
            int worstId = -1;
            int worstCount = Integer.MAX_VALUE;

            for (int id : map.keySet()) {
                if (map.get(id) < worstCount) {
                    worstCount = map.get(id);
                    worstId = id;
                }
            }
            total *= worstId;
            map.remove(worstId);
        }
        System.out.println(total);
    }
}