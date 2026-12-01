package testjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * TP2 - Part 2: JDBC
 * Requires mysql-connector-j-xx.jar in the project's build path.
 */
public class TestJDBC {

    // Q1 - connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/isimm_lab2";
    private static final String USER = "root";
    private static final String PASSWORD = "97947555"; // replace with your own

    public static void main(String[] args) {
        Connection con = null;
        try {
            // Q1 - load the driver (optional since JDBC 4, but asked by the lab)
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to isimm_lab2\n");

            // Q2 - Statement + SELECT *
            System.out.println("=== Q2: all students ===");
            displayAllStudents(con);

            // Q3 - PreparedStatement with a ? parameter
            System.out.println("\n=== Q3: students of section GL ===");
            displayStudentsBySection(con, "GL");

            // Q4 - INSERT / UPDATE / DELETE with PreparedStatement
            System.out.println("\n=== Q4: INSERT / UPDATE / DELETE ===");
            int inserted = insertStudent(con, "Amine", "GL", 16.0);
            System.out.println("INSERT -> " + inserted + " row(s) affected");

            int updated = updateGrade(con, "Sarra", 13.5);
            System.out.println("UPDATE -> " + updated + " row(s) affected");

            int deleted = deleteStudent(con, "Youssef");
            System.out.println("DELETE -> " + deleted + " row(s) affected");

            // Q5 - final verification
            System.out.println("\n=== Q5: final content of the table ===");
            displayAllStudents(con);

        } catch (ClassNotFoundException e) {
            System.err.println("JDBC driver not found: add mysql-connector-j to the build path.");
        } catch (SQLException e) {
            // Q5 - SQLException handling
            System.err.println("SQL error: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState() + " | Error code: " + e.getErrorCode());
        } finally {
            // Q5 - close the connection
            if (con != null) {
                try {
                    con.close();
                    System.out.println("\nConnection closed.");
                } catch (SQLException e) {
                    System.err.println("Error while closing the connection: " + e.getMessage());
                }
            }
        }
    }

    // Q2: Statement, executeQuery(), next(), getInt/getString/getDouble
    private static void displayAllStudents(Connection con) throws SQLException {
        Statement st = null;
        ResultSet rs = null;
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                printStudent(rs);
            }
        } finally {
            // Q5 - close ResultSet then Statement
            if (rs != null) rs.close();
            if (st != null) st.close();
        }
    }

    // Q3: PreparedStatement with a parameter
    private static void displayStudentsBySection(Connection con, String section) throws SQLException {
        String sql = "SELECT * FROM students WHERE section = ?";
        // try-with-resources closes the PreparedStatement and the ResultSet automatically
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, section);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    printStudent(rs);
                }
            }
        }
    }

    // Q4: INSERT
    private static int insertStudent(Connection con, String name, String section, double grade)
            throws SQLException {
        String sql = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, section);
            ps.setDouble(3, grade);
            return ps.executeUpdate();
        }
    }

    // Q4: UPDATE
    private static int updateGrade(Connection con, String name, double newGrade) throws SQLException {
        String sql = "UPDATE students SET grade = ? WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newGrade);
            ps.setString(2, name);
            return ps.executeUpdate();
        }
    }

    // Q4: DELETE
    private static int deleteStudent(Connection con, String name) throws SQLException {
        String sql = "DELETE FROM students WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            return ps.executeUpdate();
        }
    }

    private static void printStudent(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String section = rs.getString("section");
        double grade = rs.getDouble("grade");
        System.out.printf("ID: %-3d | Name: %-8s | Section: %-3s | Grade: %.2f%n",
                id, name, section, grade);
    }
}
