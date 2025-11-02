import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class StudentApp {

    private static final String OUTPUT_FILE = "students_sorted.txt";

    public static void main(String[] args) {
        LinkedList<Student> students = new LinkedList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter student records. Press Enter on name to finish.");
            while (true) {
                System.out.print("Name: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    break;
                }

                System.out.print("Address: ");
                String address = scanner.nextLine().trim();
                while (address.isEmpty()) {
                    System.out.print("Address cannot be empty. Enter address: ");
                    address = scanner.nextLine().trim();
                }

                Double gpa = null;
                while (gpa == null) {
                    System.out.print("GPA (0.0 - 4.0): ");
                    String gpaInput = scanner.nextLine().trim();
                    if (gpaInput.isEmpty()) {
                        System.out.println("GPA is required.");
                        continue;
                    }
                    try {
                        double parsed = Double.parseDouble(gpaInput);
                        if (parsed < 0.0 || parsed > 4.0) {
                            System.out.println("Please enter a GPA between 0.0 and 4.0.");
                        } else {
                            gpa = parsed;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid numeric GPA, for example 3.75.");
                    }
                }

                students.add(new Student(name, address, gpa));
                System.out.println("Added: " + name + " (" + String.format("%.2f", gpa) + ")");
                System.out.println();
            }
        }

        if (students.isEmpty()) {
            System.out.println("No students entered. Writing empty file: " + OUTPUT_FILE);
            writeToFile(students, OUTPUT_FILE);
            return;
        }

        Collections.sort(students, Comparator.comparing(s -> s.getName().toLowerCase()));

        writeToFile(students, OUTPUT_FILE);

        System.out.println("Saved " + students.size() + " students to " + OUTPUT_FILE);
        System.out.println("Sorted by name in ascending order.");
        try {
            System.out.println("\nPreview:");
            Files.lines(Paths.get(OUTPUT_FILE)).forEach(System.out::println);
        } catch (IOException e) {
        }
    }

    private static void writeToFile(List<Student> students, String path) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write("Name, Address, GPA");
            bw.newLine();
            for (Student s : students) {
                bw.write(s.getName() + ", " + s.getAddress() + ", " + String.format("%.2f", s.getGpa()));
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Failed to write file: " + e.getMessage());
        }
    }
}
