package com.apibility.ui.toolbar;

import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.actions.LogAnalyzerActions;

import javax.swing.*;

public class MainToolbar extends JToolBar {

    public MainToolbar() {
        super();
        addToolbarAction(LogAnalyzerActions.NEW_PROJECT_ACTION);
        addToolbarAction(LogAnalyzerActions.LOAD_PROJECT_ACTION);

        addSeparator();

        addToolbarAction(LogAnalyzerActions.NEW_LOGSET_ACTION);
        addToolbarAction(LogAnalyzerActions.DELETE_LOGSET_ACTION);

        addToolbarAction(LogAnalyzerActions.IMPORT_DATA_ACTION);
        addToolbarAction(LogAnalyzerActions.EXPORT_DATA_ACTION);
//        add(LogAnalyzerActions.DELETE_LOGSET_DATA_ACTION);

    }


    private void addToolbarAction(LogAnalyzerAction action){
        JButton button = add(action);
        String tooltipText = action.getTooltipText();
        if(tooltipText == null)
            return;

        button.setToolTipText(tooltipText);
    }
}
