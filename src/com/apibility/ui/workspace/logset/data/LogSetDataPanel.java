package com.apibility.ui.workspace.logset.data;

import com.apibility.dto.LogSet;
import com.apibility.ui.utils.layout.JPanelYBoxLayout;
import com.apibility.ui.workspace.logset.data.filter.DataFilterPanel;

import javax.swing.*;
import java.awt.*;

public class LogSetDataPanel extends JPanel {
    private LogSet logSet;
    private  LogSetDataViewPanel dataViewPanel;

    public LogSetDataPanel(LogSet logSet) {
        super();
        this.logSet = logSet;
        setLayout(new BorderLayout());
        constructPanel();
    }

    private void constructPanel() {
        dataViewPanel = new LogSetDataViewPanel(this.logSet);
        DataFilterPanel dataFilterPanel = new DataFilterPanel(dataViewPanel);
        add(new LogSetDataQuickFilterPanel(this.logSet, dataViewPanel, dataFilterPanel), BorderLayout.NORTH);
        JSplitPane splitPane = new JSplitPane(SwingConstants.HORIZONTAL, dataFilterPanel, dataViewPanel );
        add(splitPane, BorderLayout.CENTER);
    }

    public LogSetDataViewPanel getDataViewPanel(){
        return this.dataViewPanel;
    }


}
