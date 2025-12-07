import java.util.Scanner;

public class StudentMarksheet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Print header
        System.out.println("========================================================================");
        System.out.println("           Dedan Kimathi University of Technology");
        System.out.println("           School of Computer Science and IT");
        System.out.println("           Department of Computer Science");
        System.out.println("           Academic Year: 2024/2025");
        System.out.println("           STUDENT MARKSHEET (SECOND YEAR RESULTS)");
        System.out.println("========================================================================");
        System.out.println();

        // Student 1
        System.out.println("Enter details for Student 1:");
        System.out.print("Registration Number: ");
        String reg1 = input.nextLine();
        System.out.print("Full Name: ");
        String name1 = input.nextLine();
        System.out.print("CCS2201 Marks: ");
        double ccs2201_1 = input.nextDouble();
        System.out.print("CCS2202 Marks: ");
        double ccs2202_1 = input.nextDouble();
        System.out.print("CCS2203 Marks: ");
        double ccs2203_1 = input.nextDouble();
        System.out.print("CCS2204 Marks: ");
        double ccs2204_1 = input.nextDouble();
        System.out.print("CCS2205 Marks: ");
        double ccs2205_1 = input.nextDouble();
        System.out.print("CCS2206 Marks: ");
        double ccs2206_1 = input.nextDouble();
        System.out.print("CCS2211 Marks: ");
        double ccs2211_1 = input.nextDouble();
        input.nextLine(); // Clear buffer

        double total1 = ccs2201_1 + ccs2202_1 + ccs2203_1 + ccs2204_1 + ccs2205_1 + ccs2206_1 + ccs2211_1;
        double average1 = total1 / 7;

        // Student 2
        System.out.println("\nEnter details for Student 2:");
        System.out.print("Registration Number: ");
        String reg2 = input.nextLine();
        System.out.print("Full Name: ");
        String name2 = input.nextLine();
        System.out.print("CCS2201 Marks: ");
        double ccs2201_2 = input.nextDouble();
        System.out.print("CCS2202 Marks: ");
        double ccs2202_2 = input.nextDouble();
        System.out.print("CCS2203 Marks: ");
        double ccs2203_2 = input.nextDouble();
        System.out.print("CCS2204 Marks: ");
        double ccs2204_2 = input.nextDouble();
        System.out.print("CCS2205 Marks: ");
        double ccs2205_2 = input.nextDouble();
        System.out.print("CCS2206 Marks: ");
        double ccs2206_2 = input.nextDouble();
        System.out.print("CCS2211 Marks: ");
        double ccs2211_2 = input.nextDouble();
        input.nextLine(); // Clear buffer

        double total2 = ccs2201_2 + ccs2202_2 + ccs2203_2 + ccs2204_2 + ccs2205_2 + ccs2206_2 + ccs2211_2;
        double average2 = total2 / 7;

        // Student 3
        System.out.println("\nEnter details for Student 3:");
        System.out.print("Registration Number: ");
        String reg3 = input.nextLine();
        System.out.print("Full Name: ");
        String name3 = input.nextLine();
        System.out.print("CCS2201 Marks: ");
        double ccs2201_3 = input.nextDouble();
        System.out.print("CCS2202 Marks: ");
        double ccs2202_3 = input.nextDouble();
        System.out.print("CCS2203 Marks: ");
        double ccs2203_3 = input.nextDouble();
        System.out.print("CCS2204 Marks: ");
        double ccs2204_3 = input.nextDouble();
        System.out.print("CCS2205 Marks: ");
        double ccs2205_3 = input.nextDouble();
        System.out.print("CCS2206 Marks: ");
        double ccs2206_3 = input.nextDouble();
        System.out.print("CCS2211 Marks: ");
        double ccs2211_3 = input.nextDouble();
        input.nextLine(); // Clear buffer

        double total3 = ccs2201_3 + ccs2202_3 + ccs2203_3 + ccs2204_3 + ccs2205_3 + ccs2206_3 + ccs2211_3;
        double average3 = total3 / 7;

        // Student 4
        System.out.println("\nEnter details for Student 4:");
        System.out.print("Registration Number: ");
        String reg4 = input.nextLine();
        System.out.print("Full Name: ");
        String name4 = input.nextLine();
        System.out.print("CCS2201 Marks: ");
        double ccs2201_4 = input.nextDouble();
        System.out.print("CCS2202 Marks: ");
        double ccs2202_4 = input.nextDouble();
        System.out.print("CCS2203 Marks: ");
        double ccs2203_4 = input.nextDouble();
        System.out.print("CCS2204 Marks: ");
        double ccs2204_4 = input.nextDouble();
        System.out.print("CCS2205 Marks: ");
        double ccs2205_4 = input.nextDouble();
        System.out.print("CCS2206 Marks: ");
        double ccs2206_4 = input.nextDouble();
        System.out.print("CCS2211 Marks: ");
        double ccs2211_4 = input.nextDouble();
        input.nextLine(); // Clear buffer

        double total4 = ccs2201_4 + ccs2202_4 + ccs2203_4 + ccs2204_4 + ccs2205_4 + ccs2206_4 + ccs2211_4;
        double average4 = total4 / 7;

        // Student 5
        System.out.println("\nEnter details for Student 5:");
        System.out.print("Registration Number: ");
        String reg5 = input.nextLine();
        System.out.print("Full Name: ");
        String name5 = input.nextLine();
        System.out.print("CCS2201 Marks: ");
        double ccs2201_5 = input.nextDouble();
        System.out.print("CCS2202 Marks: ");
        double ccs2202_5 = input.nextDouble();
        System.out.print("CCS2203 Marks: ");
        double ccs2203_5 = input.nextDouble();
        System.out.print("CCS2204 Marks: ");
        double ccs2204_5 = input.nextDouble();
        System.out.print("CCS2205 Marks: ");
        double ccs2205_5 = input.nextDouble();
        System.out.print("CCS2206 Marks: ");
        double ccs2206_5 = input.nextDouble();
        System.out.print("CCS2211 Marks: ");
        double ccs2211_5 = input.nextDouble();

        double total5 = ccs2201_5 + ccs2202_5 + ccs2203_5 + ccs2204_5 + ccs2205_5 + ccs2206_5 + ccs2211_5;
        double average5 = total5 / 7;

        // Print formatted marksheet
        System.out.println("\n\n");
        System.out.println("Student Score Sheet");
        System.out.println("-------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-12s%-20s%-9s%-9s%-9s%-9s%-9s%-9s%-9s%-9s%-9s%-9s%-8s%n",
                "Reg No.", "Full Name", "CCS 2201", "CCS 2202", "CCS 2203",
                "CCS 2204", "CCS 2205", "CCS 2206", "CCS 2211", "TOTALS",
                "AVERAGE", "STATUS", "GRADE");
        System.out.println("------------------------------------------------------------------------------------------------------------------");

        System.out.printf("%-12s%-20s%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9s%-8s%n",
                reg1, name1, ccs2201_1, ccs2202_1, ccs2203_1, ccs2204_1,
                ccs2205_1, ccs2206_1, ccs2211_1, total1, average1, "", "");

        System.out.printf("%-12s%-20s%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9s%-8s%n",
                reg2, name2, ccs2201_2, ccs2202_2, ccs2203_2, ccs2204_2,
                ccs2205_2, ccs2206_2, ccs2211_2, total2, average2, "", "");

        System.out.printf("%-12s%-20s%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9s%-8s%n",
                reg3, name3, ccs2201_3, ccs2202_3, ccs2203_3, ccs2204_3,
                ccs2205_3, ccs2206_3, ccs2211_3, total3, average3, "", "");

        System.out.printf("%-12s%-20s%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9s%-8s%n",
                reg4, name4, ccs2201_4, ccs2202_4, ccs2203_4, ccs2204_4,
                ccs2205_4, ccs2206_4, ccs2211_4, total4, average4, "", "");

        System.out.printf("%-12s%-20s%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9.0f%-9s%-8s%n",
                reg5, name5, ccs2201_5, ccs2202_5, ccs2203_5, ccs2204_5,
                ccs2205_5, ccs2206_5, ccs2211_5, total5, average5, "", "");

        System.out.println("==================================================================================================================");

        input.close();
    }
}