package com.apibility.ui.workspace.logset.data;

import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetEntry;
import com.apibility.exceptions.LogAnalyzerException;
import com.apibility.processes.IProcessConstants;
import com.apibility.processes.IProcesses;
import com.apibility.processes.ProcessExecutionException;
import com.apibility.service.LogSetService;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.actions.LogAnalyzerActions;
import com.apibility.ui.utils.MapContainer;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.utils.components.JButtonWithActionListener;
import com.apibility.ui.workspace.logset.data.dialogs.StatisticsDialog;
import com.apibility.ui.workspace.logset.data.dialogs.ValueViewDataDialog;
import com.apibility.ui.workspace.logset.data.filter.DataFilterPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.List;

public class LogSetDataQuickFilterPanel extends JPanel {
    private LogSet logSet;
    private LogSetDataViewPanel dataViewPanel;
    private DataFilterPanel dataFilterPanel;

    public LogSetDataQuickFilterPanel(LogSet logSet, LogSetDataViewPanel dataViewPanel, DataFilterPanel dataFilterPanel) {
        this.logSet = logSet;
        this.dataViewPanel =  dataViewPanel;
        this.dataFilterPanel = dataFilterPanel;
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        add(getButtonsPanel());
        try {
            List<LogSetEntry> data =  LogSetService.getInstance().getLogSetsData(this.logSet);
            this.dataViewPanel.replaceData(data);
            this.dataFilterPanel.dataUpdated(this.logSet, data);
        } catch (LogAnalyzerException e) {
            UIUtils.displayErrorDialog("Data can not be retrieved");
        }
    }

    private JPanel getButtonsPanel(){
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 5,0));
        JButton exceptionsButton = new JButton(LogAnalyzerActions.EXCEPTIONS_DATA_ACTION);
        panel.add(exceptionsButton);

        JButton statisticsButton = new JButtonWithActionListener(LogAnalyzerActions.STATISTICS_ACTION);
        panel.add(statisticsButton);

        JButton saveDataAs = new JButton(LogAnalyzerActions.SAVE_CURRENT_SET_DATA_AS);
        panel.add(saveDataAs);

        JTextField msValue = new JTextField();
        msValue.setText("1000");
        panel.add(msValue);
        panel.add(new JLabel("ms"));
        JButtonWithActionListener differenceCalculationButton = new JButtonWithActionListener("Time difference"){
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    MapContainer mapContainer = new MapContainer(IProcessConstants.TIME_DIFFERENCE_PARAM, msValue.getText());
                    Object result = IProcesses.TIME_DIFFERENCE_PROCESS.process(mapContainer, null);
                    displayComparisonResult(result);
                } catch (ProcessExecutionException ex) {
                    ex.printStackTrace();
                }
            }
        };
        panel.add(differenceCalculationButton);
        JTextField goToLineField = new JTextField("");
        UIUtils.setSize(goToLineField, 25, 40);
        panel.add(goToLineField);
        JButton goToLineButton = new JButton("Go to line");
        goToLineButton.addActionListener(e->{ goToLineHandle(goToLineField.getText());});

        panel.add(goToLineButton);


        return panel;
    }

    private void goToLineHandle(String lineNumber){
        try {
            int lineNumberVal = Integer.parseInt(lineNumber);
            dataViewPanel.scrollToLineNumber(lineNumberVal);
        } catch (NumberFormatException e) {
            //TODO handle
            return;
        }

    }

    private void displayComparisonResult(Object result){
        String valueToDisplay = "";
        if(result instanceof List){
            List resultList = (List) result;
            for(Object obj : resultList){
                if(!(obj instanceof List)){
                    continue;
                }
                List valuesList = (List) obj;
                if(valuesList.size() != 2)
                    continue;
                Object val1 = valuesList.get(0);
                Object val2 = valuesList.get(1);
                if(!(val1 instanceof LogSetEntry) || !(val2 instanceof LogSetEntry))
                    continue;

                LogSetEntry entry1  = (LogSetEntry) val1;
                LogSetEntry entry2 = (LogSetEntry) val2;
                valueToDisplay  += entry1.getTimestampValue()+"  "+entry1.getMessageValue()+"\n\n";
                valueToDisplay  += entry2.getTimestampValue()+"  "+entry2.getMessageValue()+"\n";
                valueToDisplay  += "--------------------------------------\n" +
                                   "--------------------------------------\n\n";

            }
        }

       ValueViewDataDialog dialog = new ValueViewDataDialog(valueToDisplay);
       dialog.setVisible(true);
    }




}
