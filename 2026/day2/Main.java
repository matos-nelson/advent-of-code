import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        BufferedReader reader;
        List<String> lines = new ArrayList<String>();

        try {
            // reader = new BufferedReader(new FileReader("test_input.txt"));
            reader = new BufferedReader(new FileReader("input.txt"));
            String line = reader.readLine();

            while (line != null) {
                lines.add(line);
                line = reader.readLine();
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        String[] arr = new String[lines.size()];
        arr = lines.toArray(arr);

        long startTime = System.nanoTime();
        System.out.println(problem_p1(arr));
        long endTime = System.nanoTime();

        System.out.println("P1 Time (s): " + TimeUnit.NANOSECONDS.toSeconds(endTime - startTime) + "\n");

        startTime = System.nanoTime();
        System.out.println(problem_p2(arr));
        endTime = System.nanoTime();

        System.out.println("P2 Time (s): " + TimeUnit.NANOSECONDS.toSeconds(endTime - startTime));
    }

    static String waypoints = "roygbv";

    public static long problem_p1(String[] inputs) {
        System.out.println("Part 1....");
        String program = inputs[0];

        int waypointIndex = waypoints.indexOf('r') + 1;
        long distance = 0;
        for (int i = 0; i < program.length(); i++) {

            int index = waypoints.indexOf(program.charAt(i), waypointIndex);
            if (index == -1) {
                distance += waypoints.length() - waypointIndex;
                waypointIndex = 0;
                index = waypoints.indexOf(program.charAt(i), waypointIndex);
            }

            distance += index - waypointIndex + 1;
            waypointIndex = index + 1;
        }

        return distance;
    }

    public static long problem_p2(String[] inputs) {
        System.out.println("Part 2....");

        String program = inputs[0];
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : program.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        long distance = 0;
        int waypointIndex = waypoints.indexOf('r') + 1;
        while (map.keySet().size() != 0) {

            int maxDistance = -1;
            char maxChar = ' ';
            int maxIndex = -1;
            int startIndex = waypointIndex;
            for (char key : map.keySet()) {

                int index = waypoints.indexOf(key, startIndex);
                int curDistance = 0;
                if (index == -1) {
                    curDistance += waypoints.length() - startIndex;
                    startIndex = 0;
                    index = waypoints.indexOf(key, startIndex);
                }

                curDistance += index - startIndex + 1;

                if (curDistance > maxDistance) {
                    maxDistance = curDistance;
                    maxChar = key;
                    maxIndex = index + 1;
                }

                waypointIndex = index + 1;
            }

            distance += maxDistance;

            int freq = map.get(maxChar) - 1;
            if (freq == 0) {
                map.remove(maxChar);
            } else {
                map.put(maxChar, freq);
            }

            waypointIndex = maxIndex;
        }

        return distance;
    }
}