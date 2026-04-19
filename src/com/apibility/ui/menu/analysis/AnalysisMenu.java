package com.apibility.ui.menu.analysis;

import com.apibility.ui.actions.LogAnalyzerActions;

import javax.swing.*;

public class AnalysisMenu extends JMenu {

    public AnalysisMenu() {
        super("Analysis");
        add(LogAnalyzerActions.EXCEPTIONS_DATA_ACTION);
        add(LogAnalyzerActions.STATISTICS_ACTION);
        add(LogAnalyzerActions.LOGICS_FLOW_ANALYSIS_ACTION);
    }
}
