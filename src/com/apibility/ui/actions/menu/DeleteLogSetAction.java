package com.apibility.ui.actions.menu;


import com.apibility.Main;
import com.apibility.dto.LogSet;
import com.apibility.event.EventEnum;
import com.apibility.event.EventManager;
import com.apibility.event.IEventListener;
import com.apibility.service.ProjectService;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.project.ProjectTreeUI;
import com.apibility.ui.utils.UIUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class DeleteLogSetAction extends LogAnalyzerAction {

    public DeleteLogSetAction() {
        super("Delete LogSet", "Delete.png");
        setEnabled(false);

        EventManager.getInstance().registerListener(EventEnum.EVENT_SELECTED_LOGSET, new IEventListener() {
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
    public void setEnabled(boolean newValue) {
        super.setEnabled(newValue);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int result = JOptionPane.showConfirmDialog(Main.getMainFrame(), "Do you really want to delete LogSet?",
                "Warning", JOptionPane.OK_CANCEL_OPTION);
        if(result == JOptionPane.CANCEL_OPTION){
            return;
        }
        try {
            LogSet logSet = ApplicationContext.getInstance().getActiveLogSet();
            ProjectTreeUI.getProjectTree().deleteLogSet();
            ProjectService.getInstance().deleteLogSet(logSet);
        } catch (Throwable ex) {
            ex.printStackTrace();
        }
    }


}
