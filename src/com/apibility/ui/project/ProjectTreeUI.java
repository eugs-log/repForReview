package com.apibility.ui.project;

import com.apibility.Main;
import com.apibility.dto.LogSet;
import com.apibility.event.EventEnum;
import com.apibility.event.EventManager;
import com.apibility.models.project.LogSetTreeNode;
import com.apibility.models.project.ProjectTreeModel;
import com.apibility.service.LogSetService;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.actions.LogAnalyzerActions;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.workspace.WorkspaceTabbedPane;
import org.apache.commons.lang3.StringUtils;

import javax.swing.*;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ProjectTreeUI extends JTree {

    public boolean inited = false;

    private static ProjectTreeUI projectTree;


    public ProjectTreeUI() {

    }

    public void init(){
        UIUtils.setSize(this, 400,200);

        TreeNode tNode = new DefaultMutableTreeNode(Main.getProject().getName());
        this.setModel(new ProjectTreeModel(tNode));
        addLogSetNodes();

        JPopupMenu popupMenu = new JPopupMenu();
        popupMenu.add(LogAnalyzerActions.NEW_LOGSET_ACTION);
        popupMenu.add(LogAnalyzerActions.CLONE_LOGSET_ACTION);
        popupMenu.add(LogAnalyzerActions.RENAME_LOGSET_ACTION);
        popupMenu.add(LogAnalyzerActions.DELETE_LOGSET_ACTION);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                if(e.isPopupTrigger()){
                    popupMenu.show((JComponent) e.getSource(), e.getX(), e.getY());
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
               if(e.getClickCount() != 2){
                  return;
               }
               TreePath path = getPathForLocation(e.getX(), e.getY());
               Object object = path.getLastPathComponent();
               if(!(object instanceof LogSetTreeNode))
                  return;
               LogSetTreeNode logSetTreeNode = (LogSetTreeNode) object;
               LogSet logSet = logSetTreeNode.getLogSet();
               if(logSet == null || logSet.getDbTable() == null){
                   UIUtils.displayErrorDialog("Log set can not be loaded.");
                   return;
               }
               openLogSetTab(logSetTreeNode);
            }
        });
        addTreeSelectionListener(event ->{
            analyzeSelectionEvent(event);
        });
        inited = true;
        Main.getMainFrame().repaint();
    }

    private void openLogSetTab(LogSetTreeNode logSetTreeNode){
        WorkspaceTabbedPane.getWorkspaceTabbedPane().addLogSetTab(logSetTreeNode.getLogSet());
    }

    private void analyzeSelectionEvent(TreeSelectionEvent event){
        if(event.getPath() == null){
            EventManager.getInstance().fireEvent(EventEnum.EVENT_DESELECTED_LOGSET);
            return;
        }
        Object pathComponent = event.getPath().getLastPathComponent();
        if(!(pathComponent instanceof DefaultMutableTreeNode)) {
            EventManager.getInstance().fireEvent(EventEnum.EVENT_DESELECTED_LOGSET);
            return;
        }

        if(((DefaultMutableTreeNode) pathComponent).isRoot()){
            EventManager.getInstance().fireEvent(EventEnum.EVENT_DESELECTED_LOGSET);
            EventManager.getInstance().fireEvent(EventEnum.EVENT_PROJECT_TREE_ROOT_NODE_SELECTED);
        }
        else{
            EventManager.getInstance().fireEvent(EventEnum.EVENT_SELECTED_LOGSET);
            EventManager.getInstance().fireEvent(EventEnum.EVENT_PROJECT_TREE_ROOT_NODE_DESELECTED);
        }

        if(event.getNewLeadSelectionPath() != null){
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) pathComponent;
            LogAnalyzerActions.DELETE_LOGSET_ACTION.setEnabled(!node.isRoot());
            LogAnalyzerActions.CLONE_LOGSET_ACTION.setEnabled(!node.isRoot());
        }
        else{
            EventManager.getInstance().fireEvent(EventEnum.EVENT_DESELECTED_LOGSET);
        }
    }

    public boolean isInited(){
        return inited;
    }

    public static void display(){
        getProjectTree().init();
        Main.getMainFrame().addTree(getProjectTree());
    }

    public static ProjectTreeUI getProjectTree(){
        if(projectTree == null){
            projectTree = new ProjectTreeUI();
        }
        return projectTree;
    }

    private void addLogSetNodes(){
        List<LogSet> list =  Main.getProject().getLogSetsList();
        for(LogSet logSet: list){
            addLogSet(logSet);
        }
    }

    public void addLogSet(LogSet logSet){
        if(logSet == null || StringUtils.isEmpty(logSet.getName())){
            return;
        }
        ProjectTreeModel model = getProjectTreeModel();
        if(model == null){
            return;
        }
        model.addLogSetNode(logSet);
        expandRow(0);
        revalidate();
        repaint();
    }

    public void deleteLogSet(){
        TreePath path = this.getSelectionPath();
        ProjectTreeModel projectTreeModel = getProjectTreeModel();
        if(projectTreeModel == null){
            return;
        }
        projectTreeModel.deleteByPath(path);
        repaint();
    }

    public ProjectTreeModel getProjectTreeModel(){
        TreeModel model = this.getModel();
        if(!(model instanceof ProjectTreeModel)){
            return null;
        }
        return (ProjectTreeModel) model;
    }

    public LogSet getActiveNodeLogSet(){
        Object obj = getLastSelectedPathComponent();
        if(obj == null){
            return null;
        }
        if(!(obj instanceof LogSetTreeNode)){
            return null;
        }
        return ((LogSetTreeNode)obj).getLogSet();
    }
}
