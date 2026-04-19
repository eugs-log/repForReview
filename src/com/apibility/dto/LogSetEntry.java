package com.apibility.dto;

import com.apibility.models.data.IColumnNames;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class LogSetEntry {
    private String id;
    private Date dateOfImport;
    private String sourceFile;
    List<LogSetDynamicColumnValue> dynamicValues;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getDateOfImport() {
        return dateOfImport;
    }

    public void setDateOfImport(Date dateOfImport) {
        this.dateOfImport = dateOfImport;
    }

    public String getSourceFile() {
        return sourceFile;
    }

    public void setSourceFile(String sourceFile) {
        this.sourceFile = sourceFile;
    }

    public List<LogSetDynamicColumnValue> getDynamicValues() {
        return dynamicValues;
    }

    public void setDynamicValues(List<LogSetDynamicColumnValue> dynamicValues) {
        this.dynamicValues = dynamicValues;
    }

    public void addDynamicValue(LogSetDynamicColumnValue value){
        if(this.dynamicValues == null)
            this.dynamicValues = new ArrayList<LogSetDynamicColumnValue>();

        this.dynamicValues.add(value);
    }



    public void addDataToLatestDynamicValue(String addValue){
        if(this.dynamicValues == null)
            return;
        LogSetDynamicColumnValue logSetDynamicColumnValue = this.dynamicValues.get(this.dynamicValues.size()-1);
        if(logSetDynamicColumnValue == null){
            return;
        }
        String currentValue = logSetDynamicColumnValue.getValue();
        logSetDynamicColumnValue.setValue(currentValue+"\n"+addValue);
    }

    public String getMessageValue(){
        LogSetDynamicColumnValue value = getDynamicValue(IColumnNames.COLUMN_MESSAGE);
        return value == null ? null : value.getValue();
    }

    public LogSetDynamicColumnValue getDynamicValue(String columnName){
        if(this.dynamicValues.stream().
                filter(logSetDynamicColumnValue ->
                        logSetDynamicColumnValue.getColumnName() != null &&
                                logSetDynamicColumnValue.getColumnName().equalsIgnoreCase(columnName)).toList().size() ==0)
                {
        }
        return this.dynamicValues.stream().
                filter(logSetDynamicColumnValue ->
                        logSetDynamicColumnValue.getColumnName() != null &&
                                logSetDynamicColumnValue.getColumnName().equalsIgnoreCase(columnName)).
                findFirst().orElse(null);
    }

    public String getTimestampValue(){
        if(this.dynamicValues == null){
            return null;
        }
        LogSetDynamicColumnValue tsValue = getDynamicValue(IColumnNames.COLUMN_TIMESTAMP);
        return tsValue == null ? null : tsValue.getValue();
    }

    @Override
    public String toString() {
        String result =  "id:"+id;
        for (LogSetDynamicColumnValue value : dynamicValues){
            result += "; "+ value.getColumnName() +" : "+value.getValue();
        }
        result += "; date of import: "+this.dateOfImport;
        result += "; source file: "+this.sourceFile;
        return result;

    }

    public String toSCVRow(){
        return dynamicValues.stream().map(LogSetDynamicColumnValue :: getValue).collect(Collectors.joining(","));
    }
}
