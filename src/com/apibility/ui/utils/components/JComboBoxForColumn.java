package com.apibility.ui.utils.components;

import com.apibility.dto.LogSetColumn;

import javax.swing.*;
import java.util.Vector;

public class JComboBoxForColumn extends JComboBox {

    private LogSetColumn column;

    public JComboBoxForColumn(ComboBoxModel aModel, LogSetColumn column) {
        super(aModel);
        this.column = column;
    }

    public JComboBoxForColumn(Object[] items, LogSetColumn column) {
        super(items);
        this.column = column;
    }

    public JComboBoxForColumn(Vector items, LogSetColumn column) {
        super(items);
        this.column = column;
    }

    public JComboBoxForColumn(LogSetColumn column) {
        super();
        this.column = column;
    }

    public LogSetColumn getColumn(){
        return this.column;
    }
}
