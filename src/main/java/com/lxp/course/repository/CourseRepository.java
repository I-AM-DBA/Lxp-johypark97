package com.lxp.course.repository;

import com.lxp.course.model.Course;
import com.lxp.utility.QueryUtil;
import com.lxp.utility.ResultSetUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseRepository {
    private final Connection connection;

    public CourseRepository(Connection connection) {
        this.connection = connection;
    }

    public List<Course> findAll() {
        final String SQL = QueryUtil.getQuery("course.course.findAll");

        List<Course> courseList = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(SQL);
                ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                Course course = new Course(rs.getLong("course_id"),
                        rs.getString("course_title"),
                        rs.getString("description"),
                        ResultSetUtil.getLocalDateTime(rs, "created_at"),
                        ResultSetUtil.getLocalDateTime(rs, "updated_at"),
                        ResultSetUtil.getLocalDateTime(rs, "deleted_at"),
                        rs.getBoolean("is_public"),
                        rs.getBoolean("is_deleted"));

                courseList.add(course);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return courseList;
    }

    public Optional<Course> findById(Long id) {
        final String SQL = QueryUtil.getQuery("course.course.findById");

        try (PreparedStatement pstmt = connection.prepareStatement(SQL)) {
            pstmt.setLong(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }

                Course course = new Course(rs.getLong("course_id"),
                        rs.getString("course_title"),
                        rs.getString("description"),
                        ResultSetUtil.getLocalDateTime(rs, "created_at"),
                        ResultSetUtil.getLocalDateTime(rs, "updated_at"),
                        ResultSetUtil.getLocalDateTime(rs, "deleted_at"),
                        rs.getBoolean("is_public"),
                        rs.getBoolean("is_deleted"));

                return Optional.of(course);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
