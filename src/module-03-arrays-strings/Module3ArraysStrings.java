// Module 3: Arrays, Strings & Core Patterns
import java.util.*;

public class Module3ArraysStrings {
    // Sliding window: best k-day total, O(n)
    static int bestWindow(Workout[] w, int k) {
        int sum = 0, best = 0;
        for (int i = 0; i < w.length; i++) {
            sum += w[i].steps;
            if (i >= k) sum -= w[i - k].steps;
            if (i >= k - 1) best = Math.max(best, sum);
        }
        return best;
    }

    // Prefix sum: any range total in O(1) after O(n) setup
    static int[] prefix(Workout[] w) {
        int[] p = new int[w.length + 1];
        for (int i = 0; i < w.length; i++) p[i + 1] = p[i] + w[i].calories;
        return p;
    }

    // Frequency map on strings, O(n)
    static Map<String, Integer> activityCount(Workout[] w) {
        Map<String, Integer> m = new LinkedHashMap<>();
        for (Workout x : w) m.merge(x.activity, 1, Integer::sum);
        return m;
    }

    public static void main(String[] args) {
        Workout[] w = Workout.sample();
        System.out.println("Best 3-day steps: " + bestWindow(w, 3));
        int[] p = prefix(w);
        System.out.println("Calories, days 2 to 5: " + (p[5] - p[1]));
        System.out.println("Activity count: " + activityCount(w));
    }
}
