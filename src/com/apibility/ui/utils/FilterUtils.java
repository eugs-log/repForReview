package com.apibility.ui.utils;

import com.apibility.dto.filter.DBFilterConditionData;
import com.apibility.ui.utils.components.JComboBoxForColumn;

import java.awt.*;
import java.util.List;

public class FilterUtils {

    public static DBFilterConditionData convert(List<Component> components){
        DBFilterConditionData data =  new DBFilterConditionData();
        for(Component component : components){
            if(!(component instanceof JComboBoxForColumn)){
                continue;
            }
            JComboBoxForColumn comboBoxForColumn = (JComboBoxForColumn) component;
            data.addCondition(comboBoxForColumn.getColumn(), (String) comboBoxForColumn.getSelectedItem());
        }
        return data;
    }
}
