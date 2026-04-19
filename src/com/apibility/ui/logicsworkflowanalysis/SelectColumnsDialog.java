package com.apibility.ui.logicsworkflowanalysis;

import com.apibility.Main;
import com.apibility.dto.LogSetColumn;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.actions.analysis.LogicsWorkflowAction;
import com.apibility.ui.utils.components.JButtonWithActionListener;
import com.apibility.ui.utils.components.JDialogWithEsc;
import com.apibility.ui.utils.layout.FormBuilder;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class SelectColumnsDialog extends JDialogWithEsc {
    LogicsWorkflowAction action = null;

    public SelectColumnsDialog(LogicsWorkflowAction action) {
        super(Main.getMainFrame(), "Select columns to group");
        this.action = action;
        construct();
        setSize(380, 180);
    }


    private void construct() {
        JPanel selectColumnsPanel = new JPanel();
        List<LogSetColumn> columnList =  ApplicationContext.getInstance().getActiveLogSet().getColumnsList();
        FormBuilder builder = new FormBuilder(selectColumnsPanel);
        List<LogSetColumn> clonedArraylist = new ArrayList<>(columnList);
        LogSetColumn noChoiceLogSetColumn = new LogSetColumn();
        noChoiceLogSetColumn.setName("-");
        JComboBox firstBox = new JComboBox(clonedArraylist.toArray());
        builder.addRow(new JLabel("Column1 to group"), firstBox);

        clonedArraylist.add(0, noChoiceLogSetColumn);
        JComboBox secondBox = new JComboBox(clonedArraylist.toArray());
        builder.addRow(new JLabel("Column2 to group"), secondBox);
        JButton cancelButton = new JButtonWithActionListener("Cancel"){
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        };
        JButton okButton = new JButtonWithActionListener("OK"){
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                action.displayLogicsWorkflowUI((LogSetColumn)firstBox.getSelectedItem(),
                        (LogSetColumn)secondBox.getSelectedItem());
            }
        };
        builder.addButtonRow(cancelButton, okButton);
        add(selectColumnsPanel);
    }

}
