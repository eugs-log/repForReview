package com.apibility.dto.filter;

import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetColumn;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DBFilterConditionData {

    private LogSet logSet;
    private List<Condition> conditionList =  new ArrayList<>();
    private LocalDateTime dateFrom = null;
    private LocalDateTime dateTo = null;
    private String timeStampColumnName = null;

    public LogSet getLogSet() {
        return logSet;
    }

    public void setLogSet(LogSet logSet) {
        this.logSet = logSet;
    }

    public String getDBTable(){
        return this.logSet.getDbTable();
    }

    public void addCondition(LogSetColumn column, String value){
        conditionList.add(new Condition(column, value));
    }

    public void setDateFrom(LocalDateTime dateFrom){
        this.dateFrom = dateFrom;
    }

    public void setDateTo(LocalDateTime dateTo){
        this.dateTo = dateTo;
    }

    public LocalDateTime getDateFrom() {
        return dateFrom;
    }

    public LocalDateTime getDateTo() {
        return dateTo;
    }

    public String getTimeStampColumnName() {
        return timeStampColumnName;
    }

    public void setTimeStampColumnName(String timeStampColumnName) {
        this.timeStampColumnName = timeStampColumnName;
    }

    public List<Condition> getConditionList(){
        return conditionList;
    }


    public class Condition{
        private LogSetColumn column;
        private String columnData;

        public Condition(LogSetColumn column, String columnData) {
            this.column = column;
            this.columnData = columnData;
        }

        public String getColumnName() {
            return this.column.getName();
        }

        public String getColumnData() {
            return columnData;
        }

        public void setColumnData(String columnData) {
            this.columnData = columnData;
        }

        public boolean isMessageTypeCondition(){
            return this.column.isMessageType();
        }
    }
}
