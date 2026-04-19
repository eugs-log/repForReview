package com.apibility.ui.actions.menu;

import com.apibility.Main;
import com.apibility.dto.LogSet;
import com.apibility.event.EventEnum;
import com.apibility.event.EventManager;
import com.apibility.event.IEventListener;
import com.apibility.service.ProjectService;
import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.project.ProjectTreeUI;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.workspace.WorkspaceTabbedPane;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class NewLogSetAction extends LogAnalyzerAction {

    public NewLogSetAction() {
        super("New LogSet", "NewLogSet.png");
        setEnabled(false);

        EventManager.getInstance().registerListener(EventEnum.EVENT_PROJECT_TREE_ROOT_NODE_SELECTED, new IEventListener() {
            @Override
            public void eventFired(EventEnum event) {
                setEnabled(true);
            }
        });

        EventManager.getInstance().registerListener(EventEnum.EVENT_PROJECT_TREE_ROOT_NODE_DESELECTED, new IEventListener() {
            @Override
            public void eventFired(EventEnum event) {
                setEnabled(false);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String logSetName = JOptionPane.showInputDialog(Main.getMainFrame(), "Input LogSet name" );
        if(logSetName == null) {
            return;
        }

        if("".equals(logSetName)){
            UIUtils.displayErrorDialog("LogSet name can't be empty");
            return;
        }


        LogSet logSet = new LogSet();
        logSet.setName(logSetName);
        try {
            ProjectService.getInstance().addLogSet(logSet);
            ProjectTreeUI.getProjectTree().addLogSet(logSet);
            WorkspaceTabbedPane.getWorkspaceTabbedPane().addLogSetTab(logSet);
        } catch (Throwable ex) {
            UIUtils.displayErrorDialog("Project can't be saved");
            ex.printStackTrace();
        }
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled();
    }
}
