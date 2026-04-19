package com.apibility.models.columnmetatypes;

import com.apibility.dto.LogColumnsSQLTypeEnum;
import com.apibility.processes.loganalysis.DataFormatEnum;
import com.apibility.ui.utils.StringContainer;

import java.util.List;

public interface IColumnMetaType {

    default boolean acceptFormat(String possibleValue, StringContainer optionalValueToReturn){
        return false;
    }

    default boolean acceptFormatForColumnValues(List<String> valuesForColumn, StringContainer optionalValueToReturn){
        return false;
    }

    default boolean isDate(){
        return false;
    }

    default LogColumnsSQLTypeEnum getSQLType(){
        return null;
    }

    default boolean isTime(){
        return false;
    }

    default boolean isEmpty(){
        return false;
    }

    default boolean isLogLevel(){
        return false;
    }

    default boolean isData(){
        return false;
    }

    default boolean isNonData(){
        return false;
    }

    default boolean isMessage(){ return false;}

    default DataFormatEnum getDataFormatType(String value){return null;}
}
