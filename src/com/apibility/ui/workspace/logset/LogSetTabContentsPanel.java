package com.apibility.ui.workspace.logset;

import com.apibility.dto.LogSet;
import com.apibility.ui.workspace.logset.data.LogSetDataPanel;

import javax.swing.*;
import java.awt.*;

public class LogSetTabContentsPanel extends JPanel {

    private  LogSet logSet;
    private LogSetDataPanel logSetDataPanel;
    public LogSetTabContentsPanel(LogSet logSet) {
        super();
        this.logSet =  logSet;
        constructPanel();
    }

    private void constructPanel() {
        logSetDataPanel = new LogSetDataPanel(this.logSet);
        setLayout(new BorderLayout());
        add(logSetDataPanel, BorderLayout.CENTER);
        revalidate();
    }

    public LogSetDataPanel getLogSetDataPanel(){
        return logSetDataPanel;
    }



}
