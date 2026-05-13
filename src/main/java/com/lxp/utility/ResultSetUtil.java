package com.lxp.utility;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class ResultSetUtil {
    public static LocalDateTime getLocalDateTime(ResultSet resultSet, String columnLabel)
            throws SQLException {
        Timestamp timestamp = resultSet.getTimestamp(columnLabel);

        if (timestamp == null) {
            return null;
        }

        return timestamp.toLocalDateTime();
    }
}
