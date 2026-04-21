package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            BufferedReader bufReader = new BufferedReader(new FileReader("EMP_info.CSV"));

            String line;

            while ((line = bufReader.readLine()) != null) {
                String[] tokens = line.split("\\|");

                int id = Integer.parseInt(tokens[0].trim());
                String name = tokens[1].trim();
                double hours = Double.parseDouble(tokens[2].trim());
                double rate = Double.parseDouble(tokens[3].trim());

                Employee emp = new Employee(id, name, hours, rate);

                // Asking user for the file name

                System.out.print("Enter the name of the file employee file to process: ");
                String fileName = input.nextLine();
                System.out.print("Enter the name of the payroll file to create: ");
                String payrollFileName = input.nextLine();

                // Output as CSV file
                BufferedWriter bufWriter = new BufferedWriter(new FileWriter(payrollFileName));
                bufWriter.write("id | name | gross pay]\n");
                for (int i = 0; i < 2; i++) {
                    bufWriter.write(emp.getEmployeeId() + " | " + emp.getName() + " | " + emp.getGrossPay() + "\n");
                }
                bufWriter.close();

                /**
                 * Displaying
                 * System.out.printf("ID: %d | Name: %s | Gross Pay: %,.2f\n", emp.getEmployeeId(), emp.getName(), emp.getGrossPay());
                 */
            }


        } catch (IOException e) {
            System.out.println("Error opening file");
            e.printStackTrace();
        }
    }
}
