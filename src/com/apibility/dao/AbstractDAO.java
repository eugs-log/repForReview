package com.apibility.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AbstractDAO {

    public ResultSet executeSQL(String sql) throws SQLException {
        Statement statement = DBConnection.getConnection().createStatement();
        return statement.executeQuery(sql);

    }
}
