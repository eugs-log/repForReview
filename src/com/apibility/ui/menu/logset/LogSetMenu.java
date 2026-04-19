package com.apibility.ui.menu.logset;

import com.apibility.ui.actions.LogAnalyzerActions;

import javax.swing.*;

public class LogSetMenu extends JMenu {

    public LogSetMenu() {
        super("LogSet");
        add(LogAnalyzerActions.NEW_LOGSET_ACTION);
        add(LogAnalyzerActions.IMPORT_FROM_CLIPBOARD_ACTION);
        add(LogAnalyzerActions.CLONE_LOGSET_ACTION);
        add(LogAnalyzerActions.RENAME_LOGSET_ACTION);
        add(LogAnalyzerActions.DELETE_LOGSET_ACTION);
        add(LogAnalyzerActions.SAVE_CURRENT_SET_DATA_AS);
        add(LogAnalyzerActions.EXPORT_DATA_ACTION);
    }
}
