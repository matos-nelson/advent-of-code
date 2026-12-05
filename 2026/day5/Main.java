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
            reader = new BufferedReader(new FileReader("test_input.txt"));
            // reader = new BufferedReader(new FileReader("input.txt"));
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

    /**
     * // [9] [*9] [/2] [1->9] [oct] [bksp]
     * enum ButtonAction {
     * Append9,
     * Multiply9,
     * Divide2,
     * Replace1With9,
     * Octal,
     * Backspace,
     * }
     * 
     * static StringBuilder performAction(StringBuilder sb, ButtonAction
     * buttonAction) {
     * 
     * if (buttonAction == ButtonAction.Replace1With9) {
     * String target = buttonAction == ButtonAction.Replace1With9 ? "1" : "1";
     * String replacement = "9";
     * int index = sb.indexOf(target);
     * while (index != -1) {
     * sb = sb.replace(index, index + target.length(), replacement);
     * index += replacement.length(); // Move to the end of the replacement
     * index = sb.indexOf(target, index);
     * }
     * 
     * return sb;
     * }
     * 
     * if (buttonAction == ButtonAction.Backspace) {
     * if (sb.length() == 1) {
     * sb = sb.replace(0, 1, "0");
     * return sb;
     * }
     * 
     * return sb.deleteCharAt(sb.length() - 1);
     * }
     * 
     * if (buttonAction == ButtonAction.Append9) {
     * 
     * String valueToAppend = "9";
     * if (sb.toString().equals("0")) {
     * return sb.replace(0, 1, valueToAppend);
     * }
     * 
     * sb = sb.append(valueToAppend);
     * return sb;
     * }
     * 
     * Long value = Long.parseLong(sb.toString());
     * if (buttonAction == ButtonAction.Multiply9) {
     * 
     * Long multiplier = 9L;
     * value *= multiplier;
     * 
     * String newValue = value.toString();
     * return new StringBuilder(newValue);
     * }
     * 
     * if (buttonAction == ButtonAction.Divide2) {
     * value = (long) Math.floor(value / 2.0);
     * return new StringBuilder(value.toString());
     * }
     * 
     * String newValue = Long.toOctalString(value);
     * return new StringBuilder(newValue);
     * }
     */

    // [2] [*6] [0->9] [/2] [5] [1->9] [oct] [bksp] [*7]
    enum ButtonAction {
        Append2,
        Multiply6,
        Replace0With9,
        Divide2,
        Append5,
        Replace1With9,
        Octal,
        Backspace,
        Multiply7
    }

    static StringBuilder performAction(StringBuilder sb, ButtonAction buttonAction) {

        if (buttonAction == ButtonAction.Replace1With9 || buttonAction == ButtonAction.Replace0With9) {
            String target = buttonAction == ButtonAction.Replace0With9 ? "0" : "1";
            String replacement = "9";
            int index = sb.indexOf(target);
            while (index != -1) {
                sb = sb.replace(index, index + target.length(), replacement);
                index += replacement.length(); // Move to the end of the replacement
                index = sb.indexOf(target, index);
            }

            return sb;
        }

        if (buttonAction == ButtonAction.Backspace) {
            if (sb.length() == 1) {
                sb = sb.replace(0, 1, "0");
                return sb;
            }

            return sb.deleteCharAt(sb.length() - 1);
        }

        if (buttonAction == ButtonAction.Append2 || buttonAction == ButtonAction.Append5) {

            String valueToAppend = buttonAction == ButtonAction.Append2 ? "2" : "5";
            if (sb.toString().equals("0")) {
                return sb.replace(0, 1, valueToAppend);
            }

            sb = sb.append(valueToAppend);
            return sb;
        }

        Long value = Long.parseLong(sb.toString());
        if (buttonAction == ButtonAction.Multiply6 || buttonAction == ButtonAction.Multiply7) {

            Long multiplier = buttonAction == ButtonAction.Multiply6 ? 6L : 7L;
            value *= multiplier;
            return new StringBuilder(value.toString());
        }

        if (buttonAction == ButtonAction.Divide2) {
            value = (long) Math.floor(value / 2.0);
            return new StringBuilder(value.toString());
        }

        return new StringBuilder(Long.toOctalString(value));
    }

    public static long problem_p1(String[] inputs) {
        System.out.println("Part 1....");
        Set<String> set = new HashSet<>();
        set.add("0");

        for (ButtonAction ba1 : ButtonAction.values()) {

            StringBuilder sb = new StringBuilder("0");
            sb = performAction(sb, ba1);

            String str1 = sb.toString().trim();
            if (!set.contains(str1)) {
                set.add(str1);
            }

            for (ButtonAction ba2 : ButtonAction.values()) {
                StringBuilder sb2 = new StringBuilder(sb);
                sb2 = performAction(sb2, ba2);

                String str2 = sb2.toString().trim();
                if (!set.contains(str2)) {
                    set.add(str2);
                }

                for (ButtonAction ba3 : ButtonAction.values()) {
                    StringBuilder sb3 = new StringBuilder(sb2);
                    sb3 = performAction(sb3, ba3);
                    String str3 = sb3.toString().trim();
                    if (!set.contains(str3)) {
                        set.add(str3);
                    }
                }
            }
        }

        Long sum = 0L;
        for (String s : set) {
            sum += Long.parseLong(s);
        }

        return sum;
    }

    public static long problem_p2(String[] inputs) {
        System.out.println("Part 2....");

        Set<String> visited = new HashSet<>();
        LinkedList<String> queue = new LinkedList<>();
        queue.add("0");

        Long sum = 0L;
        while (!queue.isEmpty()) {

            String str = queue.poll();
            Long value = Long.parseLong(str);
            sum += value;

            for (ButtonAction buttonAction : ButtonAction.values()) {
                StringBuilder sb = new StringBuilder(str);
                sb = performAction(sb, buttonAction);

                String newString = sb.toString();
                Long newValue = Long.parseLong(newString);
                if (newValue > 9999) {
                    continue;
                }
                if (!visited.contains(newString)) {
                    visited.add(newString);
                    queue.add(newString);
                }
            }

        }

        return sum;
    }
}