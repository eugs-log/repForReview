package com.apibility.models.columnmetatypes;

import com.apibility.dto.LogColumnsSQLTypeEnum;
import com.apibility.ui.utils.StringContainer;

import java.util.ArrayList;
import java.util.List;

public class ColumnLogLevelType implements IColumnMetaType{

    private static final List<String> DEBUG_LEVEL_DATA = new ArrayList<>();

    static{
        DEBUG_LEVEL_DATA.add("INFO");
        DEBUG_LEVEL_DATA.add("DEBUG");
        DEBUG_LEVEL_DATA.add("ERROR");
        DEBUG_LEVEL_DATA.add("TRACE");
        DEBUG_LEVEL_DATA.add("WARN");
    }

    @Override
    public boolean acceptFormat(String possibleValue, StringContainer optionalValueToReturn) {
        return DEBUG_LEVEL_DATA.contains(possibleValue);
    }

    @Override
    public boolean acceptFormatForColumnValues(List<String> valuesForColumn, StringContainer optionalValueToReturn) {
        for(String val : valuesForColumn){
            if(!DEBUG_LEVEL_DATA.contains(val))
                return false;
        }
        return true;
    }

    @Override
    public LogColumnsSQLTypeEnum getSQLType() {
        return LogColumnsSQLTypeEnum.STRING;
    }

    @Override
    public boolean isLogLevel() {
        return true;
    }
}
