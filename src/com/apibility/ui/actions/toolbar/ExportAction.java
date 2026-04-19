package com.apibility.ui.actions.toolbar;

import com.apibility.Main;
import com.apibility.dto.LogSet;
import com.apibility.event.EventEnum;
import com.apibility.event.EventManager;
import com.apibility.event.IEventListener;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.menu.logset.ExportDataDialog;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.workspace.WorkspaceTabbedPane;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class ExportAction extends LogAnalyzerAction {

    public ExportAction() {
        super("Export", "Export.png");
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

        new ExportDataDialog().setVisible(true);

    }
}
