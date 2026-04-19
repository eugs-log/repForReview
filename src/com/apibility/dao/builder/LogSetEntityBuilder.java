package com.apibility.dao.builder;

import com.apibility.dto.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class LogSetEntityBuilder {

    public static LogSetEntry buildLogSetEntity(ResultSet resultSet, LogSet logSet) throws SQLException {
        LogSetEntry entry = new LogSetEntry();
        entry.setId(resultSet.getString(IDataBaseServiceColumns.DB_COLUMN_ID));
        fillDynamicColumnValues(resultSet, logSet, entry);
        entry.setSourceFile(resultSet.getString(IDataBaseServiceColumns.DB_COLUMN_SOURCE_FILE));
        entry.setDateOfImport(resultSet.getTimestamp(IDataBaseServiceColumns.DB_COLUMN_IMPORT_DATE));
        return entry;
    }

    private static void fillDynamicColumnValues(ResultSet resultSet, LogSet logSet, LogSetEntry entry) throws SQLException {
        List<LogSetColumn> list =  logSet.getColumnsList();
        for(LogSetColumn column: list){
            LogSetDynamicColumnValue logSetDynamicColumnValue =  new LogSetDynamicColumnValue();
            logSetDynamicColumnValue.setColumnName(column.getName());
            logSetDynamicColumnValue.setValue(resultSet.getString(column.getName()));
            entry.addDynamicValue(logSetDynamicColumnValue);
        }
    }

}
