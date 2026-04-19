package com.apibility.models.columnmetatypes;

import com.apibility.dto.LogColumnsSQLTypeEnum;
import com.apibility.ui.utils.StringContainer;

public class ColumnNonDataType implements IColumnMetaType{

    @Override
    public boolean acceptFormat(String possibleValue, StringContainer optionalValueToReturn) {
        return  possibleValue != null;
    }

    @Override
    public LogColumnsSQLTypeEnum getSQLType() {
        return LogColumnsSQLTypeEnum.STRING;
    }

    @Override
    public boolean isNonData() {
        return true;
    }
}
