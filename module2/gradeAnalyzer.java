import java.io.*;
import java.util.ArrayList;
 
public class gradeAnalyzer {
 
    public static void main(String[] args) {
        // Step 1: read scores from file
        
        int highest = Integer.MIN_VALUE; 
        int lowest = Integer.MAX_VALUE;
        ArrayList<Integer> scoreList = new ArrayList<>(readScores("scores.txt"));

        // Step 2: calculate statistics
         for (int num : scoreList) {
            if (num > highest) {
                highest = num;
            }
            if (num < lowest) {
                lowest = num;
            }
        }
         // 1. Initialize counters for each grade band
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        // 2. Loop through each score and assign it to the correct band
        for (int score : scoreList) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) { // Automatically catches 80 to 89
                countB++;
            } else if (score >= 70) { // Automatically catches 70 to 79
                countC++;
            } else if (score >= 60) { // Automatically catches 60 to 69
                countD++;
            } else {                  // Catches everything below 60
                countF++;
            }
        }
        System.out.println("=== Grade Analysis Report ===");
        System.out.println("Average score: " + calculateAverage(scoreList));
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Grade distribution:");
        System.out.println("A (90-100): " + countA);
        System.out.println("B (80-89): " + countB);
        System.out.println("C (70-79): " + countC);
        System.out.println("D (60-69): " + countD);
        System.out.println("F (below 60): " + countF);
        // Step 3: write and print report
        writeReport(scoreList,calculateAverage(scoreList), highest, lowest, "reports.txt");
    } 
 
    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scoreArrayList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    int score = Integer.parseInt(line.trim());
                    scoreArrayList.add(score);
                } catch (NumberFormatException e) {
                    System.out.println("The data is not number so skipped");
                } 
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
        return scoreArrayList;
    }
 
     //Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        int total = 0;
        double average;
        if(!scores.isEmpty()){
        for (int score : scores) {
            total += score;
        }
        average = (double) total / scores.size();
        } else {
            average = 0.0;
        }
         return average;
    } 
 
    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            // 1. Initialize counters for each grade band
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        // 2. Loop through each score and assign it to the correct band
        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) { // Automatically catches 80 to 89
                countB++;
            } else if (score >= 70) { // Automatically catches 70 to 79
                countC++;
            } else if (score >= 60) { // Automatically catches 60 to 69
                countD++;
            } else {                  // Catches everything below 60
                countF++;
            }
        }   
            writer.write("=== Grade Analysis Report ===");
            writer.newLine();
            writer.write("Average score: " + avg);
            writer.newLine();
            writer.write("Highers score: " + high);
            writer.newLine();
            writer.write("Lowest score: " + low);
            writer.newLine();
            writer.write("Grade distribution:");
            writer.newLine();
            writer.write("A (90-100): " + countA);
            writer.newLine();
            writer.write("B (80-89): " + countB);
            writer.newLine();
            writer.write("C (70-79): " + countC);
            writer.newLine();
            writer.write("D (60-69): " + countD);
            writer.newLine();
            writer.write("F (below 60): " + countF);

        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
        }
    }
} 