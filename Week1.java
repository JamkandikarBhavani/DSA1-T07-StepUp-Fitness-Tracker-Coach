 
public class Week1 {

    public static void main(String[] args) {

        int[] steps = {
            8000, 12000, 9500, 11000,
            7000, 15000, 10000
        };

        int total = 0;
        int targetDays = 0;
        int maxSteps = steps[0];
        int maxDay = 1;

        System.out.println("STEPUP FITNESS TRACKER");
        System.out.println("----------------------");

        for (int i = 0; i < steps.length; i++) {

            System.out.println(
                "Day " + (i + 1) + ": " + steps[i]
            );

            total += steps[i];

            if (steps[i] >= 10000) {
                targetDays++;
            }

            if (steps[i] > maxSteps) {
                maxSteps = steps[i];
                maxDay = i + 1;
            }
        }

        double average = (double) total / steps.length;

        System.out.println("\nWEEKLY REPORT");
        System.out.println("Total steps: " + total);
        System.out.println("Average steps: " + average);
        System.out.println("Target days: " + targetDays);
        System.out.println("Maximum steps: " + maxSteps);
        System.out.println("Best day: " + maxDay);
    }
}
