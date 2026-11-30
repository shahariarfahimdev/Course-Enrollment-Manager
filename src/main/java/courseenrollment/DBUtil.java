package courseenrollment;

import java.sql.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DBUtil {
    private final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final String URL = "jdbc:mysql://localhost:3306/course_enrollment_demo";
    private Connection conn;

    public void connect(String user, String pass) throws Exception {
        close();
        Class.forName(DRIVER);
        conn = DriverManager.getConnection(URL, user, pass);
    }

    public boolean studentExists(String studentId) throws SQLException {
        String sql = "SELECT studentId FROM Students WHERE studentId = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public ObservableList<Course> getMyCourses(String studentId) throws SQLException {
        return queryCourses("SELECT c.courseID, c.title FROM Course c JOIN Enrollment e ON c.courseID = e.courseId WHERE e.studentId = ? ORDER BY c.courseID", studentId);
    }

    public ObservableList<Course> getAvailableCourses(String studentId) throws SQLException {
        return queryCourses("SELECT c.courseID, c.title FROM Course c WHERE c.courseID NOT IN (SELECT e.courseId FROM Enrollment e WHERE e.studentId = ?) ORDER BY c.courseID", studentId);
    }

    private ObservableList<Course> queryCourses(String sql, String studentId) throws SQLException {
        ObservableList<Course> list = FXCollections.observableArrayList();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new Course(rs.getString("courseID"), rs.getString("title")));
            }
        }
        return list;
    }

    public void addCourse(String studentId, String courseID) throws SQLException {
        String sql = "INSERT INTO Enrollment (studentId, courseId, dateRegistered) VALUES (?, ?, NOW())";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            ps.setString(2, courseID);
            ps.executeUpdate();
        }
    }

    public void deleteCourse(String studentId, String courseID) throws SQLException {
        String sql = "DELETE FROM Enrollment WHERE studentId = ? AND courseId = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            ps.setString(2, courseID);
            ps.executeUpdate();
        }
    }

    public void close() throws SQLException {
        if (conn != null) { conn.close(); conn = null; }
    }
}
