package com.apibility.dao;

import com.apibility.dao.builder.LogSetEntityBuilder;
import com.apibility.dao.builder.SQLLogSetFilterBuilder;
import com.apibility.dao.util.DAOUtil;
import com.apibility.db.derby.DerbyDBDataTypes;
import com.apibility.dto.*;
import com.apibility.dto.filter.DBFilterConditionData;
import com.apibility.exceptions.ImportProcessFailedException;
import com.apibility.exceptions.IncorrectDataException;
import com.apibility.exceptions.LogAnalyzerException;
import com.apibility.exceptions.LogSetNotInitialyzedException;
import org.apache.commons.lang3.StringUtils;

import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

//TODO close all resultset and statements

public class LogSetDAO extends AbstractDAO {

    private static LogSetDAO instance = new LogSetDAO();

    public static LogSetDAO getInstance() {
        return instance;
    }

    public void createLogSetTable(LogSet logSet) throws LogSetNotInitialyzedException {
        if(logSet.getColumnsList() == null || logSet.getColumnsList().isEmpty()){
            throw new LogSetNotInitialyzedException("No columns for logset table creation");
        }
        try {
            if(checkIfTableExists(logSet)){
                return;
            }
            Connection connection =  DBConnection.getConnection();
            String tableName = DAOUtil.getNextLogSetTableName();
            int nextIndex = DAOUtil.getNextLogSetTableIndex();
            Statement st = connection.createStatement();
            String sql = "CREATE TABLE "+tableName+" ("+IDataBaseServiceColumns.DB_COLUMN_ID+" INTEGER PRIMARY KEY GENERATED ALWAYS AS IDENTITY(Start with 1, Increment by 1), "+
                    getColumnsWithTypesFromMapping(logSet)+
                    ", "+IDataBaseServiceColumns.DB_COLUMN_SOURCE_FILE+" varchar(200), "+IDataBaseServiceColumns.DB_COLUMN_IMPORT_DATE+" TIMESTAMP)";
            st.execute(sql);
            logSet.setDbTable(tableName);

            List<LogSetColumn> columnList = logSet.getColumnForIndex();
            if(columnList == null || columnList.size() != 1){
                throw new LogSetNotInitialyzedException("Log Set must contain timestamp column, which will be used for index");
            }
            sql = "create index "+columnList.get(0).getName()+"index"+nextIndex+" on "+logSet.getDbTable()+"("+columnList.get(0).getName()+")";
            st.execute(sql);
            st.close();
            commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }





    public void commit() throws SQLException {
        DBConnection.getConnection().commit();
    }

    private boolean checkIfTableExists(LogSet logSet) throws SQLException {
        if(logSet.getDbTable() == null){
            return false;
        }
        DatabaseMetaData mData = DBConnection.getConnection().getMetaData();
        ResultSet rSet = mData.getTables(null, null, null, null);
        List<String> tables = new ArrayList<String>();
        while (rSet.next()) {
            tables.add(rSet.getString("TABLE_NAME").toUpperCase());      //hardcode, cause of internal specific of metadata
        }
        return tables.contains(logSet.getDbTable().toUpperCase());
    }

    private String getColumnsWithTypesFromMapping(LogSet logSet){
        List<LogSetColumn> list =  logSet.getColumnsList();
        String result = "";
        for(LogSetColumn column : list){
            result += column.getName() +" "+ column.getType().getSqlType()+", ";
        }
        result = result.trim();

        return StringUtils.removeEnd(result, ",");
    }


    public void dropCurrentData(LogSet logSet) throws LogAnalyzerException {
        try {
            if(logSet == null || !DAOUtil.isTableExist(logSet.getDbTable())){
                return;
            }
            String sql = "DROP TABLE "+logSet.getDbTable();
            Statement st = DBConnection.getConnection().createStatement();
            st.execute(sql);


//            sql = "DROP INDEX "+columnList.get(0).getName()+"index";
//            st.execute(sql);
            st.close();
            commit();
        } catch (SQLException e) {
            throw new LogAnalyzerException(e.getMessage());
        }
    }




    public void insertLogSetEntry(LogSet logSet, LogSetEntry entry) throws SQLException, ParseException {
        String sql  = constructInsertLogSetEntrySQL(logSet, entry);

        try {
            PreparedStatement st = DBConnection.getConnection().prepareStatement(sql);
            for(int i=0; i < entry.getDynamicValues().size(); i++){
                LogSetDynamicColumnValue value =  entry.getDynamicValues().get(i);
                st.setString(i+1, value.getValue());
            }
            st.executeUpdate();
            st.close();
        } catch (SQLException e) {
            throw e;
        }
    }

    private String constructInsertLogSetEntrySQL(LogSet logSet, LogSetEntry entry) throws ParseException {
        String result  = "INSERT INTO " +logSet.getDbTable() + " VALUES (default,";//default cause it is incremental integer
        List<LogSetDynamicColumnValue> values = entry.getDynamicValues();
        for(LogSetDynamicColumnValue value : values){
            result +="?,";
        }
        result = StringUtils.removeEnd(result, ",");
        result += ",'"+entry.getSourceFile()+"'";
        result += ",'"+formatDate(new java.util.Date(), DerbyDBDataTypes.TIMESTAMP)+"'";
        result += ")";
        return result;
    }


    private String formatDate(java.util.Date date, String format) throws ParseException {
       SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
        return simpleDateFormat.format(date);
    }

    //@todo search for last 20-50 rows for same logs entries, not through all table
    //it's better to do this via the stack
    public boolean isLogSetEntryInDB(LogSet logSet, LogSetEntry entry) throws ImportProcessFailedException, SQLException, IncorrectDataException {
        String sql = "select * from "+logSet.getDbTable()+" where ";
        LogSetColumn timeStampColumn =  logSet.getColumnByColumnType(ColumnTypeEnum.TIMESTAMP);
        LogSetColumn logMessageColumn =  logSet.getColumnByColumnType(ColumnTypeEnum.LOG_MESSAGE);//todo may be remove that column from verifying what has been inserted into db
        LogSetDynamicColumnValue value = entry.getDynamicValue(timeStampColumn.getName());
        if(value == null){
            throw new ImportProcessFailedException("Needed column "+timeStampColumn.getName()+" was not found in parsed entry data");
        }
        if(logMessageColumn == null){
            throw new ImportProcessFailedException("Needed Log Message column was not found in parsed entry data");
        }
        LogSetDynamicColumnValue logSetDynamicColumnValue = entry.getDynamicValue(logMessageColumn.getName());

        sql += timeStampColumn.getName()+"=? AND  "+ logMessageColumn.getName()+" Like ?";
        PreparedStatement st = DBConnection.getConnection().prepareStatement(sql);
        String tsValue = value.getValue();
        st.setString(1, tsValue);
        st.setString(2, logSetDynamicColumnValue == null ? "" :logSetDynamicColumnValue.getValue());
        ResultSet rs  = st.executeQuery();
        try {
           return rs.next();
        } finally {
            rs.close();
            st.close();
        }
    }


    public List<LogSetEntry> getLogSetData(LogSet logSet) throws SQLException {
        if(logSet.getDbTable() == null){
            return new ArrayList<>();
        }

        String sql = "SELECT * FROM "+logSet.getDbTable();
        Statement statement = DBConnection.getConnection().createStatement();
        List<LogSetEntry> resultList = new ArrayList<LogSetEntry>();
        ResultSet resultSet = statement.executeQuery(sql);
        while(resultSet.next()){
            LogSetEntry logSetEntry =  LogSetEntityBuilder.buildLogSetEntity(resultSet, logSet);
            resultList.add(logSetEntry);
        }
        return resultList;
    }

    public List<LogSetEntry> getLogSetsDataWithExceptions(LogSet logSet) throws IncorrectDataException, SQLException {
        LogSetColumn logSetColumn = logSet.getColumnByColumnType(ColumnTypeEnum.LOG_MESSAGE);
        if(logSetColumn == null){
            return new ArrayList<>();
        }
        String sql = "SELECT * FROM "+logSet.getDbTable()+" where "+logSetColumn.getName()+" like '%Exception%'";
        Statement statement = DBConnection.getConnection().createStatement();
        List<LogSetEntry> resultList = new ArrayList<LogSetEntry>();
        ResultSet resultSet = statement.executeQuery(sql);
        while(resultSet.next()){
            LogSetEntry logSetEntry =  LogSetEntityBuilder.buildLogSetEntity(resultSet, logSet);
            resultList.add(logSetEntry);
        }
        return resultList;
    }

    public List<LogSetEntry> filterData(DBFilterConditionData conditionData) throws SQLException {
        String sql = SQLLogSetFilterBuilder.buildFilterSQL(conditionData);
        ResultSet rs = executeSQL(sql);
        List<LogSetEntry> resultList = new ArrayList<LogSetEntry>();
        while(rs.next()){
            LogSetEntry logSetEntry =  LogSetEntityBuilder.buildLogSetEntity(rs, conditionData.getLogSet());
            resultList.add(logSetEntry);
        }

        return resultList;
    }

    public HashMap<String, String> getLogSetStatistics(LogSet logSet) throws SQLException {
        if(logSet.getDbTable() == null)
            return new HashMap<>();
        String sql  = "SELECT "+logSet.getDebugLevelColumnTypeName()+", count(*) from "+logSet.getDbTable() + " group by "+
                logSet.getDebugLevelColumnTypeName();
        Statement statement = DBConnection.getConnection().createStatement();
        ResultSet  rs = statement.executeQuery(sql);
        HashMap<String, String> result = new HashMap<>();
        while(rs.next()){
            result.put(rs.getString(1), rs.getString(2));
        }
        return result;
    }

    public Date getStartLogSetDate(String tableName, LogSetColumn column) {
        try {
            String sql = "SELECT MIN("+column.getName()+") as minDate FROM "+tableName;
            Statement statement = DBConnection.getConnection().createStatement();
            ResultSet  rs = statement.executeQuery(sql);
            boolean nextExists = rs.next();
            if(!nextExists){
                return null;
            }
            Date date = rs.getTimestamp("minDate");
            return date;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Date getEndLogSetDate(String tableName,LogSetColumn column) {
        try {
            String sql = "SELECT MAX("+column.getName()+") as maxDate FROM "+tableName;
            Statement statement = DBConnection.getConnection().createStatement();
            ResultSet  rs = statement.executeQuery(sql);
            boolean nextExists = rs.next();
            if(!nextExists){
                return null;
            }
            Date date = rs.getTimestamp("maxDate");
            return date;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;

    }
}
