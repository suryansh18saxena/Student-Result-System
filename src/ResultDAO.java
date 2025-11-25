import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResultDAO {

    public int addResult(Result r) throws SQLException {
        String sql = "INSERT INTO results (student_id, marks, grade) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getStudentId());
            ps.setInt(2, r.getMarks());
            ps.setString(3, r.getGrade());
            int affected = ps.executeUpdate();
            if (affected == 0) return -1;
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    r.setResultId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    public Result findById(int resultId) throws SQLException {
        String sql = "SELECT result_id, student_id, marks, grade FROM results WHERE result_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, resultId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Result(rs.getInt("result_id"), rs.getInt("student_id"), rs.getInt("marks"), rs.getString("grade"));
                }
            }
        }
        return null;
    }

    public List<Result> findByStudentId(int studentId) throws SQLException {
        String sql = "SELECT result_id, student_id, marks, grade FROM results WHERE student_id = ?";
        List<Result> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Result(rs.getInt("result_id"), rs.getInt("student_id"), rs.getInt("marks"), rs.getString("grade")));
                }
            }
        }
        return list;
    }

    public List<Result> findAll() throws SQLException {
        String sql = "SELECT result_id, student_id, marks, grade FROM results";
        List<Result> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Result(rs.getInt("result_id"), rs.getInt("student_id"), rs.getInt("marks"), rs.getString("grade")));
            }
        }
        return list;
    }

    public boolean updateResult(Result r) throws SQLException {
        String sql = "UPDATE results SET marks = ?, grade = ? WHERE result_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, r.getMarks());
            ps.setString(2, r.getGrade());
            ps.setInt(3, r.getResultId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteResult(int resultId) throws SQLException {
        String sql = "DELETE FROM results WHERE result_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, resultId);
            return ps.executeUpdate() > 0;
        }
    }
}
