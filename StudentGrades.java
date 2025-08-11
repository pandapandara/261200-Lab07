public class StudentGrades{

    public double calculateAverage(int[] scores) {
        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException("Scores array cannot be empty.");
        }

        int sum = 0;
        for (int s : scores) {
            if (s < 0) {
                throw new IllegalArgumentException("Score cannot be less than 0.");
            }
            if (s > 100) {
                throw new IllegalArgumentException("Score cannot be greater than 100.");
            }
            sum += s;
        }

        double average = (double)sum / scores.length;

        if (average < 40.0) {
            throw new FailedSignificantlyException(
                    "Student average is " + average + ", which is a significant failure."
            );
        }

        return average;
    }
}