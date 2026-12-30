public class Workout {

    int day;
    int steps;
    int calories;
    String activity;

    public Workout(int day, String activity, int steps, int calories) {
        this.day = day;
        this.activity = activity;
        this.steps = steps;
        this.calories = calories;
    }

    public static Workout[] sample() {

        return new Workout[] {
            new Workout(1, "walk", 6200, 350),
            new Workout(2, "run", 9800, 480),
            new Workout(3, "cycle", 3100, 390),
            new Workout(4, "walk", 11200, 420),
            new Workout(5, "run", 8500, 610),
            new Workout(6, "yoga", 2000, 150)
        };
    }

    public String toString() {
        return "Day " + day + " | " + activity
                + " | " + steps + " steps"
                + " | " + calories + " kcal";
    }
}