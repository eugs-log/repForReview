package com.apibility.dto;

import com.apibility.exceptions.IncorrectDataException;

import java.util.ArrayList;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LogSet {
    private String pathToLogSet;
    private String pathToLogFile;
    private String fileStarts;
    private boolean isAutoImportMapping = true;

    private String dbTable;
    private String name;
    private List<LogSetColumn> columnsList;


    public LogSet() {
        columnsList =  new ArrayList<LogSetColumn>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDbTable() {
        return dbTable;
    }

    public void setDbTable(String dbTable) {
        this.dbTable = dbTable;
    }

    public String getPathToLogSet() {
        return pathToLogSet;
    }

    public void setPathToLogSet(String pathToLogSet) {
        this.pathToLogSet = pathToLogSet;
    }

    public boolean isAutoImportMapping() {
        return isAutoImportMapping;
    }

    public void setAutoImportMapping(boolean autoImportMapping) {
        isAutoImportMapping = autoImportMapping;
    }

    public String getPathToLogFile() {
        return pathToLogFile;
    }

    public void setPathToLogFile(String pathToLogFile) {
        this.pathToLogFile = pathToLogFile;
    }

    public void addLogSetColumn(LogSetColumn logSetColumn){
        if(logSetColumn == null)
            return;
        if(columnsList.stream().anyMatch(column -> column.getName().equalsIgnoreCase(logSetColumn.getName())))
            return;
        columnsList.add(logSetColumn);
    }

    public void clearLogSetColumn(){
        columnsList.clear();
    }

    public void removeLogSetColumn(LogSetColumn logSetColumn){
        if(logSetColumn == null){
            return;
        }
        columnsList.remove(logSetColumn);
    }

    public List<LogSetColumn> getColumnsList(){
        return columnsList;
    }

    public void setColumnsList(List<LogSetColumn> columnsList){
        this.columnsList = columnsList;
    }

    public String getFileStarts() {
        return fileStarts;
    }

    public void setFileStarts(String fileStarts) {
        this.fileStarts = fileStarts;
    }

    public LogSetColumn getColumnByColumnType(ColumnTypeEnum type) throws IncorrectDataException {
       List<LogSetColumn> columns =  this.getColumnsList().stream().
               filter(logSetColumn -> type.equals(logSetColumn.getType())).
               collect(Collectors.toList());
       if(columns.size() > 1){
           throw new IncorrectDataException("Column with type "+type.name() +" should be only one");
       }
       if(columns.isEmpty()){
           return null;
       }
       return columns.get(0);
    }

    public LogSetColumn getLogSetColumnByIndex(int index){
        return this.getColumnsList().get(index);
    }

    public List<LogSetColumn> getColumnForIndex(){
        return this.getColumnsList().stream().
                filter(LogSetColumn::isTimeStampType).
                collect(Collectors.toList());
    }

    public String getDebugLevelColumnTypeName(){
        Optional<LogSetColumn> column =  this.getColumnsList().stream().filter(LogSetColumn::isDebugLevelType).findFirst();
        return column.map(LogSetColumn::getName).orElse(null);
    }

    public LogSetColumn getTimeStampColumn(){
        Optional<LogSetColumn> column =  this.getColumnsList().stream().filter(LogSetColumn::isTimeStampType).findFirst();
        return column.orElse(null);
    }

    public LogSetColumn getMessageColumn(){
        Optional<LogSetColumn> column =  this.getColumnsList().stream().filter(LogSetColumn::isMessageType).findFirst();
        return column.orElse(null);
    }
}
