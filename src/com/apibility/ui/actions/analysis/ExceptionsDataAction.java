package com.apibility.ui.actions.analysis;

import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetEntry;
import com.apibility.exceptions.LogAnalyzerException;
import com.apibility.service.LogSetService;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.workspace.WorkspaceTabbedPane;
import com.apibility.ui.workspace.logset.data.LogSetDataViewPanel;

import java.awt.event.ActionEvent;
import java.util.List;

public class ExceptionsDataAction extends LogAnalyzerAction {
    public ExceptionsDataAction() {
        super("Exceptions", "Exceptions.png");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            LogSet logSet = ApplicationContext.getInstance().getActiveLogSet();
            List<LogSetEntry> data =  LogSetService.getInstance().getLogSetsDataWithExceptions(logSet);
            LogSetDataViewPanel logSetDataViewPanel = WorkspaceTabbedPane.getWorkspaceTabbedPane().getLogSetDataViewPanel();
            if(logSetDataViewPanel == null){
                return;
            }
            logSetDataViewPanel.replaceData(data);
        } catch (LogAnalyzerException exception) {
            UIUtils.displayErrorDialog("Data can not be retrieved");
        }
    }
}
