package com.apibility.ui.logicsworkflowanalysis;

import com.apibility.Main;
import com.apibility.dto.LogSetColumn;
import com.apibility.ui.utils.components.JDialogWithEsc;
import org.jdesktop.swingx.JXEditorPane;
import org.jdesktop.swingx.SearchFactory;

import javax.swing.*;
import java.awt.*;


public class LogicsWorkflowDialog extends JDialogWithEsc {
    private LogSetColumn column1;
    private LogSetColumn column2;
    private JXEditorPane area = null;

    public LogicsWorkflowDialog(LogSetColumn column1, LogSetColumn column2) {
        super(Main.getMainFrame());
        this.column1 = column1;
        this.column2 = column2;
        construct();
        setModal(true);

        setSize(600, 500);
        setLocationRelativeTo(null);
    }

    private void construct() {
//        JPanel panel = new JPanel();
        setLayout(new BorderLayout());
        LogicsWorkflowAnalysisTreeUI tree = new LogicsWorkflowAnalysisTreeUI(this);
        tree.init(column1, column2);
        area = new JXEditorPane();
        SearchFactory.getInstance().setCustomDialog(this);
//        area.
//        area.set
//        area.setLineWrap(true);
        area.setEditable(false);
        //  tree.setMaximumSize(new Dimension(150,Integer.MAX_VALUE));
        JScrollPane  scrollPane = new JScrollPane(tree);
//        panel.add();
        scrollPane.setPreferredSize(new Dimension(350, 800));
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollPane, new JScrollPane(area));
        scrollPane.setViewportView(tree);

//        scrollPane.setMaximumSize(new Dimension(150,Integer.MAX_VALUE));
//        add(scrollPane, BorderLayout.WEST);
//        add(new JScrollPane(area), BorderLayout.CENTER);
        add(splitPane, BorderLayout.CENTER);
        revalidate();
    }

    public void setLogText(String logMessage){
        area.setText(logMessage);
    }


}
