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
        System.out.print("Reg No."       + "    ");      // 12 spaces total
        System.out.print("Full Name"     + "              "); // 20 spaces
        System.out.print("CCS 2201"      + "   ");
        System.out.print("CCS 2202"      + "   ");
        System.out.print("CCS 2203"      + "   ");
        System.out.print("CCS 2204"      + "   ");
        System.out.print("CCS 2205"      + "   ");
        System.out.print("CCS 2206"      + "   ");
        System.out.print("CCS 2211"      + "   ");
        System.out.print("TOTALS"        + "   ");
        System.out.print("AVERAGE"       + "   ");
        System.out.print("STATUS"        + "   ");
        System.out.println("GRADE");
        System.out.println("------------------------------------------------------------------------------------------------------------------");

        System.out.print(reg1 + "            ");       // 12 spaces total
        System.out.print(name1 + "                    "); // 20 spaces total
        System.out.print((int)ccs2201_1 + "         ");
        System.out.print((int)ccs2202_1 + "         ");
        System.out.print((int)ccs2203_1 + "         ");
        System.out.print((int)ccs2204_1 + "         ");
        System.out.print((int)ccs2205_1 + "         ");
        System.out.print((int)ccs2206_1 + "         ");
        System.out.print((int)ccs2211_1 + "         ");
        System.out.print((int)total1 + "           ");
        System.out.print((int)average1 + "         ");
        System.out.print("         ");                // STATUS blank
        System.out.println("        ");               // GRADE blank + end linea

        System.out.print(reg2 + "            ");       // 12 spaces total
        System.out.print(name2 + "                    "); // 20 spaces total
        System.out.print((int)ccs2201_2 + "         ");
        System.out.print((int)ccs2202_2 + "         ");
        System.out.print((int)ccs2203_2 + "         ");
        System.out.print((int)ccs2204_2 + "         ");
        System.out.print((int)ccs2205_2 + "         ");
        System.out.print((int)ccs2206_2 + "         ");
        System.out.print((int)ccs2211_2 + "         ");
        System.out.print((int)total2 + "           ");
        System.out.print((int)average2 + "         ");
        System.out.print("         ");                // STATUS blank
        System.out.println("        ");               // GRADE blank + end line

        System.out.print(reg3 + "            ");       // 12 spaces total
        System.out.print(name3 + "                    "); // 20 spaces total
        System.out.print((int)ccs2201_3 + "         ");
        System.out.print((int)ccs2202_3 + "         ");
        System.out.print((int)ccs2203_3 + "         ");
        System.out.print((int)ccs2204_3 + "         ");
        System.out.print((int)ccs2205_3 + "         ");
        System.out.print((int)ccs2206_3 + "         ");
        System.out.print((int)ccs2211_3 + "         ");
        System.out.print((int)total3 + "           ");
        System.out.print((int)average3 + "         ");
        System.out.print("         ");                // STATUS blank
        System.out.println("        ");               // GRADE blank + end line

        System.out.print(reg4 + "            ");       // 12 spaces total
        System.out.print(name4 + "                    "); // 20 spaces total
        System.out.print((int)ccs2201_4 + "         ");
        System.out.print((int)ccs2202_4 + "         ");
        System.out.print((int)ccs2203_4 + "         ");
        System.out.print((int)ccs2204_4 + "         ");
        System.out.print((int)ccs2205_4 + "         ");
        System.out.print((int)ccs2206_4 + "         ");
        System.out.print((int)ccs2211_4 + "         ");
        System.out.print((int)total4 + "           ");
        System.out.print((int)average4 + "         ");
        System.out.print("         ");                // STATUS blank
        System.out.println("        ");               // GRADE blank + end line

        System.out.print(reg5 + "            ");       // 12 spaces total
        System.out.print(name5 + "                    "); // 20 spaces total
        System.out.print((int)ccs2201_5 + "         ");
        System.out.print((int)ccs2202_5 + "         ");
        System.out.print((int)ccs2203_5 + "         ");
        System.out.print((int)ccs2204_5 + "         ");
        System.out.print((int)ccs2205_5 + "         ");
        System.out.print((int)ccs2206_5 + "         ");
        System.out.print((int)ccs2211_5 + "         ");
        System.out.print((int)total5 + "           ");
        System.out.print((int)average5 + "         ");
        System.out.print("         ");                // STATUS blank
        System.out.println("        ");               // GRADE blank + end line

        System.out.println("==================================================================================================================");

        input.close();
    }
}