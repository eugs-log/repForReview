package com.apibility.models.columnmetatypes;

import com.apibility.dto.LogColumnsSQLTypeEnum;
import com.apibility.processes.loganalysis.DataFormatEnum;
import com.apibility.ui.utils.LoggerStringUtils;
import com.apibility.ui.utils.StringContainer;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

public class ColumnDataType implements IColumnMetaType{



    @Override
    public boolean acceptFormat(String possibleValue, StringContainer optionalValueToReturn) {
        return LoggerStringUtils.startEndsAndNotContainsBetween(possibleValue, "[", "]") ||
                LoggerStringUtils.startEndsAndNotContainsBetween(possibleValue, "{", "}") ||
                LoggerStringUtils.startEndsAndNotContainsBetween(possibleValue, "(", ")");
    }

    @Override
    public boolean acceptFormatForColumnValues(List<String> valuesForColumn, StringContainer optionalValueToReturn) {
        for(String val : valuesForColumn){
            if(!LoggerStringUtils.startEndsAndNotContainsBetween(val, "[", "]") &&
                    !LoggerStringUtils.startEndsAndNotContainsBetween(val, "{", "}") &&
                    !LoggerStringUtils.startEndsAndNotContainsBetween(val, "(", ")"))
                return false;
        }
        return true;
    }

    @Override
    public DataFormatEnum getDataFormatType(String value) {
        if(StringUtils.isEmpty(value)){
            return null;
        }
        if(value.endsWith("]")){
            return DataFormatEnum.BRACKETS_SQUARE;
        }
        else if(value.endsWith("}")){
            return DataFormatEnum.BRACKETS_CURVE;
        }
        else if(value.endsWith(")")){
            return DataFormatEnum.BRACKET_SIMPLE;
        }
        return null;
    }

    @Override
    public LogColumnsSQLTypeEnum getSQLType() {
        return LogColumnsSQLTypeEnum.STRING;
    }

    @Override
    public boolean isData() {
        return true;
    }
}
