// Module 1: Complexity & Algorithmic Thinking
public class Module1Complexity {
    // O(n) time, O(1) space
    static int totalSteps(Workout[] w) {
        int sum = 0;
        for (Workout x : w) sum += x.steps;
        return sum;
    }

    // O(n^2): checks every pair
    static int bestGainSlow(Workout[] w) {
        int best = 0;
        for (int i = 0; i < w.length; i++)
            for (int j = i + 1; j < w.length; j++)
                best = Math.max(best, w[j].steps - w[i].steps);
        return best;
    }

    // O(n): remembers the smallest value seen so far
    static int bestGainFast(Workout[] w) {
        int min = Integer.MAX_VALUE, best = 0;
        for (Workout x : w) {
            min = Math.min(min, x.steps);
            best = Math.max(best, x.steps - min);
        }
        return best;
    }

    public static void main(String[] args) {
        Workout[] w = Workout.sample();
        System.out.println("Total steps [O(n)]: " + totalSteps(w));
        System.out.println("Best improvement [O(n^2)]: " + bestGainSlow(w));
        System.out.println("Best improvement [O(n)]: " + bestGainFast(w));
    }
}
