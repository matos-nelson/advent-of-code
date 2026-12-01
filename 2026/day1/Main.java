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

    public static long problem_p1(String[] inputs) {
        System.out.println("Part 1....");

        Map<Long, Integer> map = new HashMap<>();
        for (String input : inputs) {
            Long key = Long.parseLong(input);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        TreeMap<Integer, List<Long>> countMap = new TreeMap<>(Comparator.reverseOrder());
        for (Map.Entry<Long, Integer> entry : map.entrySet()) {
            long key = entry.getKey();
            int count = entry.getValue();

            List<Long> values = countMap.getOrDefault(count, new ArrayList<>());
            values.add(key);

            countMap.put(count, values);
        }

        List<Long> top3 = new ArrayList<>();
        while (top3.size() != 3) {

            List<Long> values = countMap.pollFirstEntry().getValue();
            for (Long value : values) {
                top3.add(value);
                if (top3.size() > 3) {
                    break;
                }
            }
        }

        return top3.get(0) * top3.get(1) * top3.get(2);
    }

    public static long problem_p2(String[] inputs) {
        System.out.println("Part 2....");
        Map<Long, Integer> map = new HashMap<>();
        for (String input : inputs) {
            Long key = Long.parseLong(input);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        TreeMap<Integer, List<Long>> countMap = new TreeMap<>();
        for (Map.Entry<Long, Integer> entry : map.entrySet()) {
            long key = entry.getKey();
            int count = entry.getValue();

            List<Long> values = countMap.getOrDefault(count, new ArrayList<>());
            values.add(key);

            countMap.put(count, values);
        }

        List<Long> bottom3 = new ArrayList<>();
        while (bottom3.size() != 3) {

            List<Long> values = countMap.pollFirstEntry().getValue();
            for (Long value : values) {
                bottom3.add(value);
                if (bottom3.size() > 3) {
                    break;
                }
            }
        }

        return bottom3.get(0) * bottom3.get(1) * bottom3.get(2);
    }
}