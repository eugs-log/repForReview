package com.apibility.ui.actions.menu;

import com.apibility.Main;
import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetColumn;
import com.apibility.dto.LogSetEntry;
import com.apibility.event.EventEnum;
import com.apibility.event.EventManager;
import com.apibility.event.IEventListener;
import com.apibility.service.LogSetService;
import com.apibility.service.ProjectService;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.project.ProjectTreeUI;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.workspace.WorkspaceTabbedPane;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class SaveCurrentSetDataAction extends LogAnalyzerAction {

    public SaveCurrentSetDataAction() {
        super("Save current set data", "SaveAs.png");
        setEnabled(false);

        EventManager.getInstance().registerListener(EventEnum.EVENT_LOGSETDATA_LOADED, new IEventListener() {
            @Override
            public void eventFired(EventEnum event) {
                setEnabled(true);
            }
        });

        EventManager.getInstance().registerListener(EventEnum.EVENT_DESELECTED_LOGSET, new IEventListener() {
            @Override
            public void eventFired(EventEnum event) {
                setEnabled(false);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        LogSet currentLogSet = ApplicationContext.getInstance().getActiveLogSet();
        if(currentLogSet == null) {
            UIUtils.displayErrorDialog("There is no current log set");
            return;
        }
        String logSetName = JOptionPane.showInputDialog(Main.getMainFrame(), "Input New Log Set Name" );
        if(logSetName == null)
            return;

        if("".equals(logSetName)){
            UIUtils.displayErrorDialog("LogSet name can't be empty");
            return;
        }

        List<LogSetEntry> currentData =  WorkspaceTabbedPane.getWorkspaceTabbedPane().getLogSetDataViewPanel().getData();
        if(currentData == null){
            UIUtils.displayErrorDialog("Log set data is empty. Can not continue.");
            return;
        }
        List<LogSetColumn> columnList = currentLogSet.getColumnsList();
        LogSet logSet = new LogSet();
        logSet.setName(logSetName);
        logSet.setColumnsList(columnList);

        try {
            ProjectService.getInstance().addLogSet(logSet);
            LogSetService.getInstance().insertLogSetEntries(logSet, currentData);
            ProjectService.getInstance().saveCurrentProject();
            ProjectTreeUI.getProjectTree().addLogSet(logSet);
            WorkspaceTabbedPane.getWorkspaceTabbedPane().addLogSetTab(logSet);

        } catch (Throwable ex) {
            UIUtils.displayErrorDialog("Project can't be saved");
            ex.printStackTrace();
        }
    }
}
