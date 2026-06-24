package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {

    // Store Employee
    public boolean saveEmployee(Employee employee) {

        Connection connection = DBUtil.getConnection();

        String query = "INSERT INTO employee2(empId, empName, designation) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, employee.getEmpId());
            ps.setString(2, employee.getEmpName());
            ps.setString(3, employee.getDesignation());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update Employee
    public boolean updateEmployee(Employee employee) {

        Connection connection = DBUtil.getConnection();

        String query = "UPDATE employee2 SET empName = ?, designation = ? WHERE empId = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, employee.getEmpName());
            ps.setString(2, employee.getDesignation());
            ps.setInt(3, employee.getEmpId());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Employee
    public boolean deleteEmployee(int empId) {

        Connection connection = DBUtil.getConnection();

        String query = "DELETE FROM employee2 WHERE empId = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, empId);

            int row = ps.executeUpdate();

            return row > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Fetch One Employee
    public Employee getEmployee(int empId) {

        Connection connection = DBUtil.getConnection();

        String query = "SELECT * FROM employee2 WHERE empId = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, empId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Employee emp = new Employee();

                emp.setEmpId(rs.getInt("empId"));
                emp.setEmpName(rs.getString("empName"));
                emp.setDesignation(rs.getString("designation"));

                return emp;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Fetch All Employees
    public ArrayList<Employee> getAllEmployees() {

        Connection connection = DBUtil.getConnection();

        String query = "SELECT * FROM employee2";

        ArrayList<Employee> al = new ArrayList<Employee>();

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee emp = new Employee();

                emp.setEmpId(rs.getInt("empId"));
                emp.setEmpName(rs.getString("empName"));
                emp.setDesignation(rs.getString("designation"));

                al.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return al;
    }
}