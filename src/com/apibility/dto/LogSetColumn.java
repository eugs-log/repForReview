package com.apibility.dto;

public class LogSetColumn {
    private String name;
    private String format;
    private ColumnTypeEnum type;
    private boolean isIndex = false;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public ColumnTypeEnum getType() {
        return type;
    }

    public void setType(ColumnTypeEnum type) {
        this.type = type;
    }

    public boolean isMustBeIndexed(){
        return this.type == ColumnTypeEnum.TIMESTAMP;
    }

    public boolean isMessageType(){
        return this.type ==  ColumnTypeEnum.LOG_MESSAGE;
    }

    public boolean isTimeStampType() {
        return this.type == ColumnTypeEnum.TIMESTAMP;
    }

    public boolean isDebugLevelType() {
        return this.type == ColumnTypeEnum.LOG_LEVEL;
    }



    public String getRegExp(){
        if(format != null && !format.isEmpty()){
            return format;
        }
        return type.getRegExp();
    }

    @Override
    public String toString() {
        return getName();
    }
}
