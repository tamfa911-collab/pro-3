import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class CourseManager {
    private ArrayList<Double> marks = new ArrayList<>();
    private final String FILE_NAME = "marks.txt";

    public CourseManager() {
        readFromFile();
    }

    public void addMark(double mark) {
        marks.add(mark);
    }

    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (double m : marks) {
                writer.write(m + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }

    private void readFromFile() {
        marks.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                marks.add(Double.parseDouble(line));
            }
        } catch (IOException e) {
            System.out.println("No existing file found");
        }
    }

    public void printMarks() {
        for (int i = 0; i < marks.size(); i++) {
            System.out.println("Course " + (i + 1) + ": " + marks.get(i));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseManager manager = new CourseManager();

        System.out.print("How many courses? ");
        int count = sc.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter mark for course " + (i + 1) + ": ");
            double mark = sc.nextDouble();
            manager.addMark(mark);
        }

        manager.saveToFile();
        manager.printMarks();
    }
}
