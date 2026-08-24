import java.util.ArrayList;
import java.util.List;

public class Main {

    static class Solutions {
        public List<List<Integer>> generate(int numRows) {
            List<List<Integer>> triangle = new ArrayList<>();

            for (int i = 0; i < numRows; i++) {
                List<Integer> row = new ArrayList<>();
                long val = 1;
                row.add((int) val);

                for (int j = 1; j <= i; j++) {
                    val = val * (i - j + 1) / j;
                    row.add((int) val);
                }

                triangle.add(row);
            }
            return triangle;
        }
    }

    public static void main(String[] args) {
        Solutions solution = new Solutions();
        int numRows = 5;
        List<List<Integer>> result = solution.generate(numRows);

        System.out.println(result);
    }
}