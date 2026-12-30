// Module 2: Recursion & Recursive Thinking
public class Module2Recursion {
    // O(n) time, O(n) call stack
    static int totalCalories(Workout[] w, int i) {
        if (i == w.length) return 0;
        return w[i].calories + totalCalories(w, i + 1);
    }

    // Current streak of days meeting the goal, counting backwards
    static int streak(Workout[] w, int i, int goal) {
        if (i < 0 || w[i].steps < goal) return 0;
        return 1 + streak(w, i - 1, goal);
    }

    // Backtracking: exercise combinations that burn exactly the target
    static void plans(String[] names, int[] kcal, int start, int left, String chosen) {
        if (left == 0) {
            System.out.println("  Plan:" + chosen);
            return;
        }
        for (int i = start; i < names.length; i++)
            if (kcal[i] <= left)
                plans(names, kcal, i + 1, left - kcal[i], chosen + " " + names[i]);
    }

    public static void main(String[] args) {
        Workout[] w = Workout.sample();
        System.out.println("Total calories: " + totalCalories(w, 0));
        System.out.println("Current streak (goal 10000): " + streak(w, w.length - 1, 10000));
        System.out.println("Plans for 500 kcal:");
        plans(new String[]{"walk", "run", "cycle", "yoga", "skip"},
              new int[]{200, 300, 250, 150, 250}, 0, 500, "");
    }
}
