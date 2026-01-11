package studentapp.dao;

import studentapp.model.*;
import java.sql.*;
import java.util.*;

public class StudentDAO {

    private final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private final String USER = "root";
    private final String PASSWORD = "Sudarshan@369";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Check if ID exists
    public boolean idExists(int id)
    {
        String sql = "SELECT id FROM student WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Add student
    public void addStudent(Student s)
    {
        String sql = "INSERT INTO student VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getMarks());
            ps.executeUpdate();

        }
        catch (SQLException e) {
            System.out.println("ID already exists in database");
        }
    }

    // By Id

    public List<Student> searchById(int id)
    {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student WHERE id=?";

        try (Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("marks")
                ));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        return list;
    }

    // By Name
    public List<Student> searchByName(String name) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student WHERE name LIKE ?";

        try (Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next())
            {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("marks")
                ));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        return list;
    }

    // Get all students
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("marks")
                ));
            }

        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        return list;
    }

    // Update marks
    public boolean updateMarks(int id, int marks) {
        String sql = "UPDATE student SET marks=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, marks);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Highest marks
    public List<Student> getHighestMarks() {
        List<Student> list = new ArrayList<>();
        String sql = """
            SELECT * FROM student
            WHERE marks = (SELECT MAX(marks) FROM student)
            """;

        try (Connection con = getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("marks")
                ));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Lowest marks
    public List<Student> getLowestMarks() {
        List<Student> list = new ArrayList<>();
        String sql = """
            SELECT * FROM student
            WHERE marks = (SELECT MIN(marks) FROM student)
            """;

        try (Connection con = getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("marks")
                ));
            }
        } 
        catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Top 3 students
    public List<Student> getTop3Students() {
        List<Student> list = new ArrayList<>();
        String sql = """
            SELECT * FROM student
            ORDER BY marks DESC
            LIMIT 3
            """;

        try (Connection con = getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("marks")
                ));
            }
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Delete student
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM student WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}