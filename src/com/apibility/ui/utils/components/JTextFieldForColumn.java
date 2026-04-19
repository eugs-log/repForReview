package com.apibility.ui.utils.components;

import com.apibility.dto.LogSetColumn;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class JTextFieldForColumn extends JTextFieldWithEnterListener {

    private LogSetColumn logSetColumn;

    public JTextFieldForColumn( LogSetColumn column) {
        logSetColumn = column;
    }


    public LogSetColumn getColumn(){
        return this.logSetColumn;
    }


}
