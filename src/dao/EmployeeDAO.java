package dao;

import model.Employee;
import util.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public List<Employee> getAll() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getString("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("birthday"),
                        rs.getString("phone_number"),
                        rs.getString("email")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void insert(Employee e) {
        String sql = "INSERT INTO employee VALUES (?,?,?,?,?)";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getBirthday());
            ps.setString(4, e.getPhoneNumber());
            ps.setString(5, e.getEmail());
            ps.executeUpdate();

        } catch (Exception ex) { ex.printStackTrace(); }
    }

    public Employee getById(String id) {
        Employee e = null;
        try {
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM employee WHERE employee_id=?"
            );
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                e = new Employee(
                        rs.getString("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("birthday"),
                        rs.getString("phone_number"),
                        rs.getString("email")
                );
            }

        } catch (Exception ex) { ex.printStackTrace(); }
        return e;
    }

    public void update(Employee e) {
        String sql = "UPDATE employee SET employee_name=?, birthday=?, phone_number=?, email=? WHERE employee_id=?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getEmployeeName());
            ps.setString(2, e.getBirthday());
            ps.setString(3, e.getPhoneNumber());
            ps.setString(4, e.getEmail());
            ps.setString(5, e.getEmployeeId());
            ps.executeUpdate();

        } catch (Exception ex) { ex.printStackTrace(); }
    }

    public void delete(String id) {
        try {
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM employee WHERE employee_id=?"
            );
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Employee> search(String keyword) {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employee WHERE employee_id LIKE ? OR employee_name LIKE ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Employee(
                        rs.getString("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("birthday"),
                        rs.getString("phone_number"),
                        rs.getString("email")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }
}
