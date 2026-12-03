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

    private static boolean isValid(int m, int n, int row, int col) {

        if (row < 0 || row >= m || col < 0 || col >= n) {
            return false;
        }

        return true;
    }

    private static List<List<Integer>> getAllDiagonals(char[][] graph, int m, int n, int row, int col) {
        List<List<Integer>> diagonals = new ArrayList<>();
        int[][] directions = new int[][] {
                { -1, -1 },
                { -1, 1 },
                { 1, -1 },
                { 1, 1 }
        };

        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];

            while (isValid(m, n, r, c)) {
                if (graph[r][c] == '#') {
                    diagonals.add(List.of(r, c));
                }

                r += direction[0];
                c += direction[1];
            }
        }

        return diagonals;
    }

    public static long problem_p1(String[] inputs) {
        System.out.println("Part 1....");
        int m = inputs.length;
        int n = inputs[0].length();
        char[][] graph = new char[m][n];
        for (int i = 0; i < m; i++) {
            graph[i] = inputs[i].toCharArray();
        }

        long countOfSquares = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (graph[i][j] == '#') {
                    List<List<Integer>> diagonals = getAllDiagonals(graph, m, n, i, j);
                    for (List<Integer> d : diagonals) {

                        double xc = (i + d.get(0)) / 2.0;
                        double yc = (j + d.get(1)) / 2.0;

                        double dx = (i - d.get(0)) / 2.0;
                        double dy = (j - d.get(1)) / 2.0;

                        int x3 = (int) (xc - dy);
                        int y3 = (int) (yc + dx);

                        int x4 = (int) (xc + dy);
                        int y4 = (int) (yc - dx);

                        if (isValid(m, n, x3, y3) && isValid(m, n, x4, y4) && graph[x3][y3] == '#'
                                && graph[x4][y4] == '#') {
                            countOfSquares++;
                        }
                    }
                }
            }
        }

        return countOfSquares / 4L;
    }

    public static long problem_p2(String[] inputs) {
        System.out.println("Part 2....");
        int m = inputs.length;
        int n = inputs[0].length();
        char[][] graph = new char[m][n];
        for (int i = 0; i < m; i++) {
            graph[i] = inputs[i].toCharArray();
        }

        long countOfSquares = 0;
        List<List<Integer>> points = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (graph[i][j] == '#') {
                    points.add(List.of(i, j));
                }
            }
        }

        for (int i = 0; i < points.size(); i++) {
            int x1 = points.get(i).get(0);
            int y1 = points.get(i).get(1);
            for (int j = i + 1; j < points.size(); j++) {

                int x2 = points.get(j).get(0);
                int y2 = points.get(j).get(1);

                int dx = x2 - x1;
                int dy = y2 - y1;

                int x3 = x1 - dy;
                int y3 = y1 + dx;

                int x4 = x2 - dy;
                int y4 = y2 + dx;
                if (isValid(m, n, x3, y3) &&
                        isValid(m, n, x4, y4) &&
                        graph[x3][y3] == '#' &&
                        graph[x4][y4] == '#') {
                    countOfSquares++;
                }

                x3 = x1 + dy;
                y3 = y1 - dx;

                x4 = x2 + dy;
                y4 = y2 - dx;
                if (isValid(m, n, x3, y3) &&
                        isValid(m, n, x4, y4) &&
                        graph[x3][y3] == '#' &&
                        graph[x4][y4] == '#') {
                    countOfSquares++;
                }
            }
        }

        return countOfSquares / 4L;
    }
}