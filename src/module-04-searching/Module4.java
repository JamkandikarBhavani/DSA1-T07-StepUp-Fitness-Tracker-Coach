// Module 4: Searching & Binary Search
import java.util.*;

public class Module4Searching {
    // O(n), works on unsorted data
    static int linearSearch(Workout[] w, String activity) {
        for (int i = 0; i < w.length; i++)
            if (w[i].activity.equalsIgnoreCase(activity)) return i;
        return -1;
    }

    // O(log n), first index with value >= target (sorted input)
    static int lowerBound(int[] a, int target) {
        int lo = 0, hi = a.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    public static void main(String[] args) {
        Workout[] w = Workout.sample();
        int i = linearSearch(w, "cycle");
        System.out.println(i >= 0 ? "First cycle: " + w[i] : "Not found");

        int[] steps = new int[w.length];
        for (int k = 0; k < w.length; k++) steps[k] = w[k].steps;
        Arrays.sort(steps);
        System.out.println("Days meeting 10000 steps: " + (steps.length - lowerBound(steps, 10000)));
    }
}
