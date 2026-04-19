package com.apibility.dao;

import com.apibility.Main;
import com.apibility.dto.Project;

import java.lang.reflect.InvocationTargetException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static final String DB_DRIVER = "org.apache.derby.jdbc.EmbeddedDriver";
    private static final String DB_PROTOCOL = "jdbc:derby:";
    private static Connection connection;


    public static Connection initDBConnection(){
        if(connection != null){
            return connection;
        }
        Project project = Main.getProject();
        try {
            Class.forName(DB_DRIVER).getDeclaredConstructor(null).newInstance();
            connection = DriverManager.getConnection(DB_PROTOCOL + project.getProjectPath()+"/"+
                    project.getName() + ";create=true", new Properties());
            connection.setAutoCommit(false);
            return connection;
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    public static Connection getConnection(){
        if(connection == null){
            initDBConnection();
        }
        return connection;
    }
}
