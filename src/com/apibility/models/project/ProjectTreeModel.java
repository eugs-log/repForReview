package com.apibility.models.project;

import com.apibility.dto.LogSet;
import com.apibility.ui.workspace.WorkspaceTabbedPane;

import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;


public class ProjectTreeModel extends DefaultTreeModel {

    public ProjectTreeModel(TreeNode treeNode) {
        super(treeNode);
    }

    public void addLogSetNode(LogSet logSet){
        Object root = getRoot();
        if(!(root instanceof DefaultMutableTreeNode)){
            return;
        }
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode) root;

        LogSetTreeNode logSetTreeNode = new LogSetTreeNode(logSet);

        insertNodeInto(logSetTreeNode, defaultMutableTreeNode, ((DefaultMutableTreeNode) root).getChildCount());
//        defaultMutableTreeNode.add(logSetTreeNode);
    }

    public void deleteByPath(TreePath path) {
        Object component = path.getLastPathComponent();
        if(!(component instanceof LogSetTreeNode)){
            return;
        }
        LogSetTreeNode logSetTreeNode = (LogSetTreeNode) component;
        removeNodeFromParent(logSetTreeNode);
        WorkspaceTabbedPane.getWorkspaceTabbedPane().removeTab(logSetTreeNode.getLogSet());
    }

}
