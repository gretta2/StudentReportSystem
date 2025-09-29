import  java.io.*;
import java.util.Scanner;

public class StudentReportSystem {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            String fileName = "Students";
            System.out.println("Enter student name:");
            String name = sc.nextLine();

            System.out.println("Enter Roll number:");
            String rollNo = sc.nextLine();

            System.out.println("Enter marks:");
            int marks = sc.nextInt();

            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true));
            writer.write("Name:" + name + ",Roll No: " + rollNo + ", Marks: " + marks);
            writer.newLine();
            writer.close();


            System.out.println("\n students details saved successfully!\n");

            BufferedReader reader = new BufferedReader(new FileReader("Students.txt"));
            String line;
            System.out.println("Student report:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);

            }
            reader.close();
        } catch (IOException e) {
            System.out.println("file error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("invalid input: " + e.getMessage());
        }
    }

}

