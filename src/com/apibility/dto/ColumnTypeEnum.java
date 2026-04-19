package com.apibility.dto;

public enum ColumnTypeEnum {
    DATE("DATE", "[0-9\\-:.\s]*"), STRING("varchar(32000)", "[.\\S]*"),
    LOG_LEVEL("varchar(50)", "[.\\S]*"), INT("INTEGER", "[0-9]*"),
    LOG_MESSAGE("clob", ".*"), TIMESTAMP("TIMESTAMP","[0-9\\-:.\s]*");
    String sqlType;
    String regExp;

    private ColumnTypeEnum(String sqlType, String defaultRegExp){
        this.sqlType = sqlType;
        this.regExp = defaultRegExp;
    }

    public String getSqlType() {
        return sqlType;
    }

    public String getRegExp() {
        return regExp;
    }
}
