package com.apibility.ui.actions;

import com.apibility.event.EventEnum;
import com.apibility.event.IEventListener;
import com.apibility.ui.utils.UIUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class LogAnalyzerAction extends AbstractAction implements IEventListener {

    public LogAnalyzerAction(String name) {
        super(name);
    }

    public LogAnalyzerAction(String name, Icon icon) {
        super(name, icon);
    }


    public LogAnalyzerAction(String name, String  iconName) {
        super(name, UIUtils.getStandardIcon(iconName) );
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    public String getTooltipText(){
       return (String) super.getValue(Action.NAME);
    }
}
