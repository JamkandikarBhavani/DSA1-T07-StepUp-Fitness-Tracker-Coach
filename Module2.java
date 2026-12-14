
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Module2 {

    public static void main(String[] args) {

        String[] workouts = {
            "Running",
            "Cycling",
            "Running",
            "Walking",
            "Cycling",
            "Running",
            "Yoga",
            "Walking"
        };

        HashMap<String, Integer> frequency =
            new HashMap<>();

        HashSet<String> uniqueWorkouts =
            new HashSet<>();

        // Count workout frequency
        for (String workout : workouts) {

            frequency.put(
                workout,
                frequency.getOrDefault(workout, 0) + 1
            );

            uniqueWorkouts.add(workout);
        }

        System.out.println("STEPUP WORKOUT TRACKER");
        System.out.println("----------------------");

        System.out.println("\nWorkout Frequency:");

        for (Map.Entry<String, Integer> entry
                : frequency.entrySet()) {

            System.out.println(
                entry.getKey() + ": " + entry.getValue()
            );
        }

        // Find most frequent workout
        String mostFrequent = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry
                : frequency.entrySet()) {

            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        System.out.println("\nUnique Workouts:");
        System.out.println(uniqueWorkouts);

        System.out.println(
            "\nMost Frequent Workout: " + mostFrequent
        );

        System.out.println(
            "Frequency: " + maxCount
        );
    }
}
