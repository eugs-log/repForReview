package com.apibility.models.columnmetatypes;

//special mark type for the column

public class ColumnMessageType implements IColumnMetaType{




    @Override
    public boolean isMessage() {
        return true;
    }
}
