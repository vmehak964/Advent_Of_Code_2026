// PART 1 SOLUTION
/* 
import java.util.*;
import java.io.*;

public class Day3 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("input3.txt"));

        ArrayList<String> lines = new ArrayList<>();
        while (sc.hasNextLine()) {
            lines.add(sc.nextLine());
        }
        sc.close();

        int rows = lines.size();
        int cols = lines.get(0).length();
        long count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (lines.get(i).charAt(j) != '#') continue;

                for (int k = 1; i + k < rows && j + k < cols; k++) {
                    if (lines.get(i).charAt(j + k) == '#' &&
                        lines.get(i + k).charAt(j) == '#' &&
                        lines.get(i + k).charAt(j + k) == '#') {
                        count++;
                    }
                }
            }
        }
        System.out.println(count);
    }
}
*/



// PART 2 SOLUTION

import java.util.*;
import java.io.*;

public class Day3 {
    static ArrayList<String> lines = new ArrayList<>();
    static int rows;
    static int cols;
    static boolean check(int x, int y) {
        if (x < 0 || y < 0 || x >= cols || y >= rows) return false;
        return lines.get(y).charAt(x) == '#';
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("input3.txt"));

        
        while (sc.hasNextLine()) {
            lines.add(sc.nextLine());
        }
        sc.close();

        rows = lines.size();
        cols = lines.get(0).length();
        int max = Math.max(rows, cols);
        long count = 0;

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                if (!check(x, y)) continue;

                for (int i = 1; i < max; i++) {
                    for (int j = 0; j < max; j++) {
                        if (check(x + i, y + j) &&
                            check(x + i - j, y + i + j) &&
                            check(x - j, y + i)) {
                            count++;
                        }
                    }
                }
            }
        }
        System.out.println(count);
    }
}