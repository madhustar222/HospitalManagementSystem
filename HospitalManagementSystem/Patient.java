package HostelManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
    private Connection connection;
    private Scanner scanner;

    public Patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addPatient() {
        System.out.print("Enter patient name: ");
        String name = scanner.next();
        System.out.print("Enter patient age: ");
        int age = scanner.nextInt();
        System.out.print("Enter patient gender: ");
        String gender = scanner.next();

        try {
            String query = "INSERT INTO patients(name, age, gender) VALUES(?, ?, ?)";
            PreparedStatement prepstat = connection.prepareStatement(query);
            prepstat.setString(1, name);
            prepstat.setInt(2, age);
            prepstat.setString(3, gender);
            int affectedRows = prepstat.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Patient added successfully!");
            } else {
                System.out.println("Failed to add patient.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewPatients() {
        String query = "SELECT * FROM patients";
        try {
            PreparedStatement prepstat = connection.prepareStatement(query);
            ResultSet resultSet = prepstat.executeQuery();
            System.out.println("Patients: ");
            System.out.println("+------------+--------------------+--------+----------+");
            System.out.println("| Patient ID |       Name         |  Age   |  Gender  |");
            System.out.println("+------------+--------------------+--------+----------+");
            while (resultSet.next()) {
                int id        = resultSet.getInt("id");
                String name   = resultSet.getString("name");
                int age       = resultSet.getInt("age");
                String gender = resultSet.getString("gender");
                System.out.printf("| %-11d| %-19s| %-7d| %-9s|%n", id, name, age, gender);
            }
            System.out.println("+------------+--------------------+--------+----------+");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getPatientById(int id) {
        String query = "SELECT * FROM patients WHERE id=?";
        try {
            PreparedStatement prepstat = connection.prepareStatement(query);
            prepstat.setInt(1, id);
            ResultSet resultSet = prepstat.executeQuery();
            if (resultSet.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}