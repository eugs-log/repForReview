package com.apibility.ui.workspace.logset.data.datamodel;

import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetColumn;
import com.apibility.dto.LogSetDynamicColumnValue;
import com.apibility.dto.LogSetEntry;

import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.util.Vector;

public class LogSetUITableDataModel extends DefaultTableModel {

    private LogSet logSet;
    private List<LogSetEntry> data;
    public LogSetUITableDataModel(List<LogSetEntry> data, LogSet logSet) {
        super(0,  logSet.getColumnsList().size()+3);
        this.logSet = logSet;
        this.data = data;
        setData(data);
    }


    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    @Override
    public String getColumnName(int column) {
        int columnAmount = this.logSet.getColumnsList().size()+3;
        if(column == 0){
            return "id";
        }
        if(column > 0 && column < columnAmount-2){
            LogSetColumn columnValue = this.logSet.getLogSetColumnByIndex(column-1);
            return columnValue.getName();
        }
        if(column == columnAmount -2){
            return "Date of import";
        }
        else if(column == columnAmount -1){
            return "Source file";
        }
        return "-";
    }

    private void setData(List<LogSetEntry> data) {
        if(data == null)
            return;
        this.dataVector.clear();
        for(LogSetEntry entry : data) {
            Vector row = new Vector();
            row.add(entry.getId());
            List<LogSetDynamicColumnValue> dynamicColumnValues = entry.getDynamicValues();
            for (LogSetDynamicColumnValue value : dynamicColumnValues) {
                row.add(value.getValue());
            }
            row.add(entry.getDateOfImport());
            row.add(entry.getSourceFile());
            dataVector.add(row);
        }
        fireTableDataChanged();
    }

    public List<LogSetEntry> getData(){
        return data;
    }
}
