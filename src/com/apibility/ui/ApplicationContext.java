package com.apibility.ui;

import com.apibility.dto.LogSet;
import com.apibility.ui.project.ProjectTreeUI;
import com.apibility.ui.workspace.WorkspaceTabbedPane;

//todo may be create better version of application context then

public class ApplicationContext {

    private static ApplicationContext instance = new ApplicationContext();

    public static ApplicationContext getInstance(){
        return instance;
    }

    public LogSet getActiveLogSet(){
        ProjectTreeUI.getProjectTree().getActiveNodeLogSet();
        LogSet logSet = WorkspaceTabbedPane.getWorkspaceTabbedPane().getActiveTabLogSet();
        if(logSet != null){
            return logSet;
        }

        return ProjectTreeUI.getProjectTree().getActiveNodeLogSet();
    }
}
