package com.apibility.ui.actions.analysis;

import com.apibility.dto.LogSetColumn;
import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.logicsworkflowanalysis.LogicsWorkflowDialog;
import com.apibility.ui.logicsworkflowanalysis.SelectColumnsDialog;

import java.awt.event.ActionEvent;

public class LogicsWorkflowAction extends LogAnalyzerAction {

    public LogicsWorkflowAction() {
        super("Logics Workflow");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        new SelectColumnsDialog(this).setVisible(true);
    }

    public void displayLogicsWorkflowUI(LogSetColumn column1, LogSetColumn column2){
        new LogicsWorkflowDialog(column1, column2).setVisible(true);
    }
}
