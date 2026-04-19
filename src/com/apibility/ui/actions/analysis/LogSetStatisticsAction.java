package com.apibility.ui.actions.analysis;

import com.apibility.dto.LogSet;
import com.apibility.exceptions.LogAnalyzerException;
import com.apibility.service.LogSetService;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.workspace.logset.data.dialogs.StatisticsDialog;

import java.awt.event.ActionEvent;
import java.util.HashMap;

public class LogSetStatisticsAction extends LogAnalyzerAction {

    public LogSetStatisticsAction() {
        super("Statistics", "Statistics.png");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            LogSet logSet = ApplicationContext.getInstance().getActiveLogSet();
            HashMap<String, String> statistics = LogSetService.getInstance().getLogSetStatistics(logSet);
            new StatisticsDialog(statistics).setVisible(true);

        } catch (LogAnalyzerException ex) {
            ex.printStackTrace();
        }
    }

}