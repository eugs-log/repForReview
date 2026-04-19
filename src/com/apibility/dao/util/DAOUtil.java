package com.apibility.dao.util;

import com.apibility.dao.DBConnection;
import com.apibility.db.derby.DBData;

import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOUtil {

    public static String getNextLogSetTableName() throws SQLException {
        int nextIndex = getNextLogSetTableIndex();
        return DBData.LOG_TABLE_PREFIX+nextIndex;
    }


    public static int getNextLogSetTableIndex() throws SQLException {
        DatabaseMetaData metaData = DBConnection.getConnection().getMetaData();
        ResultSet resultSet = metaData.getTables(null, "APP", null, null);
        int countForTableName = 1;
        List<String> tables = new ArrayList<>();
        while (resultSet.next()) {
            tables.add(resultSet.getString("TABLE_NAME"));
          //  return countForTableName;
        }

        while(true && countForTableName < 10000) {
            if(!tables.contains(DBData.LOG_TABLE_PREFIX+countForTableName)){
                return countForTableName;
            }
            countForTableName++;
        }


        return countForTableName;
    }


    public static boolean isTableExist(String candidateDBTable) throws SQLException {
        if(candidateDBTable == null){
            return false;
        }
        DatabaseMetaData metaData = DBConnection.getConnection().getMetaData();
        ResultSet resultSet = metaData.getTables(null, "APP", candidateDBTable, null);
        return resultSet.next();
    }



}
