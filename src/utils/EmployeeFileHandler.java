package utils;

import model.Employee;

import java.io.*;
import java.util.*;

public class EmployeeFileHandler {

    public static void saveEmployee(Employee employee) {
        try {
            FileWriter writer = new FileWriter("data/employees.txt", true);
            writer.write(
                    employee.getId() + "," +
                    employee.getName() + "," +
                    employee.getAge() + "," +
                    employee.getDepartment() + "," +
                    employee.getRole() + "," +
                    employee.getSalary() + System.lineSeparator()
            );
            writer.close();
            System.out.println("Employee saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving employee.");
        }
    }

    public static void readEmployees() {
        try {
            File file = new File("data/employees.txt");
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                if (!data.trim().isEmpty()) System.out.println(data);
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }

    public static List<Employee> loadAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        try {
            File file = new File("data/employees.txt");
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String data = reader.nextLine().trim();
                if (data.isEmpty()) continue;
                String[] parts = data.split(",");
                if (parts.length == 6) {
                    Employee emp = new Employee(
                            Integer.parseInt(parts[0]),
                            parts[1],
                            Integer.parseInt(parts[2]),
                            parts[3],
                            parts[4],
                            Double.parseDouble(parts[5])
                    );
                    employees.add(emp);
                }
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        return employees;
    }

    public static Employee searchEmployeeById(int id) {
        try {
            File file = new File("data/employees.txt");
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String data = reader.nextLine().trim();
                if (data.isEmpty()) continue;
                String[] parts = data.split(",");
                if (parts.length == 6 && Integer.parseInt(parts[0]) == id) {
                    reader.close();
                    return new Employee(
                            Integer.parseInt(parts[0]),
                            parts[1],
                            Integer.parseInt(parts[2]),
                            parts[3],
                            parts[4],
                            Double.parseDouble(parts[5])
                    );
                }
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        return null;
    }

    public static boolean deleteEmployeeById(int id) {
        File inputFile = new File("data/employees.txt");
        File tempFile = new File("data/temp_employees.txt");
        boolean deleted = false;
        try {
            Scanner reader = new Scanner(inputFile);
            FileWriter writer = new FileWriter(tempFile);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                if (data.trim().isEmpty()) continue;
                String[] parts = data.split(",");
                if (Integer.parseInt(parts[0]) == id) {
                    deleted = true;
                    continue;
                }
                writer.write(data + System.lineSeparator());
            }
            reader.close();
            writer.close();
            inputFile.delete();
            tempFile.renameTo(inputFile);
        } catch (IOException e) {
            System.out.println("Error deleting employee.");
        }
        return deleted;
    }

    public static int countEmployees() {
        return loadAllEmployees().size();
    }
}