import java.util.*;
import java.io.*;

public class Day1 {
    public static void main(String[] args) throws FileNotFoundException {
        HashMap<Integer, Integer> map = new HashMap<>();
        Scanner sc = new Scanner(new File("input.txt"));
        while (sc.hasNextInt()) {
            int num = sc.nextInt();
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        sc.close();

        List<Integer> keys = new ArrayList<>(map.keySet());
    }
}