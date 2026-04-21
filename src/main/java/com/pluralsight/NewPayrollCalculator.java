package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class NewPayrollCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            // Input File
            System.out.print("Enter the name of the file employee file to process: ");
            String fileName = input.nextLine();
            BufferedReader bufReader = new BufferedReader(new FileReader(fileName));

            // Output File
            System.out.print("Enter the name of the payroll file to create: ");
            String payrollFileName = input.nextLine();
            BufferedWriter bufWriter = new BufferedWriter(new FileWriter(payrollFileName));

            bufWriter.write("id | name | gross pay\n");

            // Reading Lines
            String line;
            while ((line = bufReader.readLine()) != null) {
                String[] tokens = line.split("\\|");

                int id = Integer.parseInt(tokens[0].trim());
                String name = tokens[1].trim();
                double hours = Double.parseDouble(tokens[2].trim());
                double rate = Double.parseDouble(tokens[3].trim());

                // Creating Objects
                Employee emp = new Employee(id, name, hours, rate);

                bufWriter.write(String.format("%d | %s | %.2f\n", emp.getEmployeeId(), emp.getName(), emp.getGrossPay()));
            }
            bufReader.close();
            bufWriter.close();

        } catch (IOException e) {
            System.out.println("Error concerning file");
            e.printStackTrace();
        }
    }
}
