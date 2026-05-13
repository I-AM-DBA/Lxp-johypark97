package com.lxp.course.repository;

import com.lxp.course.exception.UpdatingManyRowsException;
import com.lxp.course.model.Course;
import com.lxp.utility.QueryUtil;
import com.lxp.utility.ResultSetUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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

    public Optional<Course> findById(Long courseId) {
        final String SQL = QueryUtil.getQuery("course.course.findById");

        try (PreparedStatement pstmt = connection.prepareStatement(SQL)) {
            pstmt.setLong(1, courseId);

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

    public boolean isCourseExists(Long courseId) {
        final String SQL = QueryUtil.getQuery("course.course.isCourseExists");

        try (PreparedStatement pstmt = connection.prepareStatement(SQL)) {
            pstmt.setLong(1, courseId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (!rs.next()) {
                    return false;
                }

                return rs.getBoolean(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Long insertCourse(Course course) {
        final String SQL = QueryUtil.getQuery("course.course.insertCourse");

        try (PreparedStatement pstmt = connection.prepareStatement(SQL,
                Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, course.getCourseTitle());
            pstmt.setString(2, course.getDescription());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows != 1) {
                if (affectedRows == 0) {
                    throw new RuntimeException("Creating course failed, no rows affected.");
                }

                throw new UpdatingManyRowsException(
                        "Unexpected number of rows affected when creating course: " + affectedRows);
            }

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (!generatedKeys.next()) {
                    throw new SQLException("Creating course failed, no ID obtained.");
                }

                // return the created course ID
                return generatedKeys.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Long updateCourse(Course course) {
        final String SQL = QueryUtil.getQuery("course.course.updateCourse");

        try (PreparedStatement pstmt = connection.prepareStatement(SQL)) {
            pstmt.setString(1, course.getCourseTitle());
            pstmt.setString(2, course.getDescription());
            pstmt.setLong(3, course.getCourseId());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows != 1) {
                if (affectedRows == 0) {
                    throw new RuntimeException("Updating course failed, no rows affected.");
                }

                throw new UpdatingManyRowsException(
                        "Unexpected number of rows affected when updating course: " + affectedRows);
            }

            return course.getCourseId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Long publishCourse(Long courseId) {
        final String SQL = QueryUtil.getQuery("course.course.publishCourse");

        try (PreparedStatement pstmt = connection.prepareStatement(SQL)) {
            pstmt.setLong(1, courseId);

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows != 1) {
                if (affectedRows == 0) {
                    throw new RuntimeException("Publishing course failed, no rows affected.");
                }

                throw new UpdatingManyRowsException(
                        "Unexpected number of rows affected when publishing course: "
                                + affectedRows);
            }

            return courseId;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Long deleteCourse(Long courseId) {
        final String SQL = QueryUtil.getQuery("course.course.deleteCourse");

        try (PreparedStatement pstmt = connection.prepareStatement(SQL)) {
            pstmt.setLong(1, courseId);

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows != 1) {
                if (affectedRows == 0) {
                    throw new RuntimeException("Deleting course failed, no rows affected.");
                }

                throw new UpdatingManyRowsException(
                        "Unexpected number of rows affected when deleting course: " + affectedRows);
            }

            return courseId;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
