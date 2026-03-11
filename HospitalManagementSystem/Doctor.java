package HostelManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor {
    private Connection connection;

    public Doctor(Connection connection) {
        this.connection = connection;
    }

    public void viewDoctors() {
        String query = "SELECT * FROM doctors";
        try {
            PreparedStatement prepstat = connection.prepareStatement(query);
            ResultSet resultSet = prepstat.executeQuery();
            System.out.println("Doctors: ");
            System.out.println("+------------+--------------------+------------------------+");
            System.out.println("| Doctor ID  |       Name         |    Specialization      |");
            System.out.println("+------------+--------------------+------------------------+");
            while (resultSet.next()) {
                int id                = resultSet.getInt("id");
                String name           = resultSet.getString("name");
                String specialization = resultSet.getString("specialization");
                System.out.printf("| %-11d| %-19s| %-23s|%n", id, name, specialization);
            }
            System.out.println("+------------+--------------------+------------------------+");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int id) {
        String query = "SELECT * FROM doctors WHERE id=?";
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