import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentGrades std = new StudentGrades();

        try {
            System.out.print("Enter scores (comma-separated): ");
            String line = sc.nextLine();
            String[] parts = line.split(",");

            if (parts.length == 0 || (parts.length == 1 && parts[0].trim().isEmpty())) {
                throw new IllegalArgumentException("Scores array cannot be empty.");
            }

            int[] scores = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                scores[i] = Integer.parseInt(parts[i].trim());
            }

            double avg = std.calculateAverage(scores);
            System.out.println("Average score: " + avg);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter a valid number for scores. " + e.getMessage());
        } catch (FailedSignificantlyException e) {
            System.out.println("Significant Failure: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Grade calculation process concluded.");
            sc.close();
        }
    }
}
