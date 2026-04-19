package com.apibility.ui.logicsworkflowanalysis;

import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetColumn;
import com.apibility.dto.LogSetDynamicColumnValue;
import com.apibility.dto.LogSetEntry;
import com.apibility.exceptions.LogAnalyzerException;
import com.apibility.models.project.LogSetTreeNode;
import com.apibility.service.LogSetService;
import com.apibility.ui.ApplicationContext;

import javax.swing.*;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class LogicsWorkflowAnalysisTreeUI extends JTree {
    private LogicsWorkflowDialog dialog = null;

    public LogicsWorkflowAnalysisTreeUI(LogicsWorkflowDialog logicsWorkflowDialog) {
        dialog = logicsWorkflowDialog;
    }

    public void init(LogSetColumn column1, LogSetColumn column2){
        try {
         //   UIUtils.setSize(this, 400,200);
            DefaultMutableTreeNode tNode = new DefaultMutableTreeNode("Logic Workflow");
            builtTree(column1, column2, tNode);
            setModel(new LogicsWorkflowTreeModel(tNode));

            addTreeSelectionListener(new TreeSelectionListener() {
                @Override
                public void valueChanged(TreeSelectionEvent e) {
                    displayLogMessageFromTree(e.getPath());
                }
            });

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseReleased(MouseEvent e) {

                }

                @Override
                public void mousePressed(MouseEvent e) {
                    displayLogMessageFromTree(getPathForLocation(e.getX(), e.getY()));
                }
            });
        } catch (LogAnalyzerException e) {
            e.printStackTrace();
        }
    }

    private void displayLogMessageFromTree(TreePath path){
        if(path == null)
            return;
        Object object = path.getLastPathComponent();
        if(!(object instanceof LogicsWorkflowTreeNode))
            return;
        LogicsWorkflowTreeNode logSetTreeNode = (LogicsWorkflowTreeNode) object;
        dialog.setLogText(logSetTreeNode.getLogMessage());
    }

    private void builtTree(LogSetColumn column1, LogSetColumn column2, DefaultMutableTreeNode tNode) throws LogAnalyzerException {
        LogSet logSet = ApplicationContext.getInstance().getActiveLogSet();
        List<LogSetEntry> data =  LogSetService.getInstance().getLogSetsData(logSet);
        String currrentFirstColumnData = null;
        DefaultMutableTreeNode currentNode = null;
        for(LogSetEntry entry : data){
            LogSetDynamicColumnValue firstColumnValue = entry.getDynamicValue(column1.getName());
            String firstColumnContents = firstColumnValue.getValue();
            if(currrentFirstColumnData == null){
                currrentFirstColumnData = firstColumnContents;
                currentNode = new LogicsWorkflowFolderNode(firstColumnContents);
                tNode.add(currentNode);
                addValueToNode(currentNode, column2, entry);
            }
            else if(!currrentFirstColumnData.equals(firstColumnContents)){
                currrentFirstColumnData = firstColumnContents;
                currentNode = new LogicsWorkflowFolderNode(firstColumnContents);
                tNode.add(currentNode);
                addValueToNode(currentNode, column2, entry);
            }
            else{
                addValueToNode(currentNode, column2, entry);
            }
        }

    }

    private void addValueToNode(DefaultMutableTreeNode currentNode, LogSetColumn column, LogSetEntry entry){
        currentNode.add(new LogicsWorkflowTreeNode(entry, column));
    }


    private DefaultMutableTreeNode getTreeRootNode(){
        return (DefaultMutableTreeNode) getModel().getRoot();
    }

    private class LogicsWorkflowTreeModel extends DefaultTreeModel{

        public LogicsWorkflowTreeModel(TreeNode root) {
            super(root);
        }
    }

    private class LogicsWorkflowTreeNode extends  DefaultMutableTreeNode{
        private LogSetEntry innerLogSetEntry;
        private LogSetColumn innerLogSetColumn;
        private String innerContents = "";

        public LogicsWorkflowTreeNode(LogSetEntry entry, LogSetColumn column) {
            super();
            innerLogSetEntry = entry;
            innerLogSetColumn = column;
            LogSetDynamicColumnValue firstColumnValue = entry.getDynamicValue(column.getName());
            if(firstColumnValue == null){
                innerContents = entry.getId();
            }
            else
                innerContents = entry.getId()+" "+firstColumnValue.getValue();
        }

        @Override
        public String toString() {
            return innerContents;
        }

        public String getLogMessage(){
            return innerLogSetEntry.getMessageValue();
        }
    }

    private class LogicsWorkflowFolderNode extends DefaultMutableTreeNode{

        public LogicsWorkflowFolderNode(Object userObject) {
            super(userObject);
        }

        @Override
        public String toString() {
            String valueToReturn =  super.toString();
            valueToReturn = valueToReturn + " ("+getChildCount()+")";
            return valueToReturn;
        }
    }
}
