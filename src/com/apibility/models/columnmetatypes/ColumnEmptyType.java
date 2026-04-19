package com.apibility.models.columnmetatypes;

import com.apibility.ui.utils.StringContainer;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

public class ColumnEmptyType implements IColumnMetaType{

    @Override
    public boolean acceptFormatForColumnValues(List<String> valuesForColumn, StringContainer optionalValueToReturn) {
        for(String val : valuesForColumn){
            if(!StringUtils.isEmpty(val))
                return false;
        }
        return true;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }
}
