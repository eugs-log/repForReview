package com.apibility.service;

import com.apibility.dao.LogSetDAO;
import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetColumn;
import com.apibility.dto.LogSetEntry;
import com.apibility.dto.filter.DBFilterConditionData;
import com.apibility.exceptions.ImportProcessFailedException;
import com.apibility.exceptions.IncorrectDataException;
import com.apibility.exceptions.LogAnalyzerException;
import com.apibility.exceptions.LogSetNotInitialyzedException;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class LogSetService {
    private static LogSetService instance = new LogSetService();

    public static LogSetService getInstance() {
        return instance;
    }

    public void createLogSetTable(LogSet logSet) throws LogSetNotInitialyzedException {
        LogSetDAO.getInstance().createLogSetTable(logSet);
    }

    public void dropCurrentData(LogSet logSet) throws LogAnalyzerException {
        LogSetDAO.getInstance().dropCurrentData(logSet);
    }

    public void insertLogSetEntry(LogSet logSet, LogSetEntry entry) throws SQLException, ParseException {
        LogSetDAO.getInstance().insertLogSetEntry(logSet, entry);
    }

    public void insertLogSetEntries(LogSet logSet, List<LogSetEntry> entries) throws SQLException, ParseException,
            LogSetNotInitialyzedException {
        createLogSetTable(logSet);
        int i = 0;
        int overallCount = entries.size();
        for(LogSetEntry entry: entries){
            i++;
            insertLogSetEntry(logSet, entry);
            System.out.println("Current progress "+i+" from "+overallCount);
        }
        LogSetDAO.getInstance().commit();
    }



    public boolean isLogSetEntryInDB(LogSet logSet, LogSetEntry entry) throws LogAnalyzerException {
        try {
            return LogSetDAO.getInstance().isLogSetEntryInDB(logSet, entry);
        } catch (ImportProcessFailedException | SQLException | IncorrectDataException e) {
            e.printStackTrace();
            throw new LogAnalyzerException(e.getMessage());
        }
    }


    public List<LogSetEntry> getLogSetsData(LogSet logSet) throws LogAnalyzerException {
        try {
            return LogSetDAO.getInstance().getLogSetData(logSet);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new LogAnalyzerException("Data can not be retrieved", e);
        }
    }

    public List<LogSetEntry> filterData(DBFilterConditionData conditionData){
        try {
            return LogSetDAO.getInstance().filterData(conditionData);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<LogSetEntry> getLogSetsDataWithExceptions(LogSet logSet) throws LogAnalyzerException {
        try {
            return LogSetDAO.getInstance().getLogSetsDataWithExceptions(logSet);
        } catch (SQLException | IncorrectDataException e) {
            e.printStackTrace();
            throw new LogAnalyzerException("Data can not be retrieved", e);
        }
    }

    public HashMap<String, String> getLogSetStatistics(LogSet logSet) throws LogAnalyzerException {
        try {
            return LogSetDAO.getInstance().getLogSetStatistics(logSet);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new LogAnalyzerException("Data can not be retrieved", e);
        }
    }

    public Date getStartLogSetDate(String tableName, LogSetColumn column) {
        return LogSetDAO.getInstance().getStartLogSetDate(tableName, column);
    }

    public Date getEndLogSetDate(String tableName,LogSetColumn column) {
        return LogSetDAO.getInstance().getEndLogSetDate(tableName, column);
    }
}
