package com.apibility.ui.workspace;

import com.apibility.Main;
import com.apibility.dto.LogSet;
import com.apibility.event.EventEnum;
import com.apibility.event.EventManager;
import com.apibility.ui.workspace.logset.LogSetTabContentsPanel;
import com.apibility.ui.workspace.logset.data.LogSetDataViewPanel;

import javax.swing.*;
import java.awt.*;

public class WorkspaceTabbedPane extends JTabbedPane {
    private static WorkspaceTabbedPane workspaceTabbedPane = new WorkspaceTabbedPane();

    private WorkspaceTabbedPane() {
        super();
        this.setTabLayoutPolicy(JTabbedPane.WRAP_TAB_LAYOUT);
    }

    public static WorkspaceTabbedPane getWorkspaceTabbedPane(){
        return workspaceTabbedPane;
    }

    public void addLogSetTab(LogSet logSet){
        if(isTabWithThatLogSetExist(logSet)){//todo optimize that if, cause it is twice times, when it is called
            //getIndexbyLogset
            selectTabWithLogSet(logSet);
            return;
        }

        super.addTab(logSet.getName(), new LogSetTabContentsPanel(logSet));
        this.setTabComponentAt(getTabCount()-1, new LogSetTabComponent(this, logSet));
        selectTabWithLogSet(logSet);
        EventManager.getInstance().fireEvent(EventEnum.EVENT_LOGSETDATA_LOADED);
        Main.getMainFrame().addWorkspaceTabbedPane();
    }

    private void selectTabWithLogSet(LogSet logSet){
        int index = getIndexByLogSet(logSet);
        setSelectedIndex(index);
    }

    private boolean isTabWithThatLogSetExist(LogSet logSet){
        int index = getIndexByLogSet(logSet);
        return index != -1;
    }

    public LogSet getActiveTabLogSet(){
        LogSetTabComponent tab = getSelectedTab();
        if(tab == null){
            return null;
        }
        return tab.getLogSet();
    }

    public LogSetTabComponent getSelectedTab(){
        int selectedIndex = workspaceTabbedPane.getSelectedIndex();
        if(selectedIndex == -1){
            return null;
        }
        return (LogSetTabComponent) workspaceTabbedPane.getTabComponentAt(selectedIndex);
    }

    public void removeTab(LogSet logSet) {
        int index = getIndexByLogSet(logSet);
        if(index == -1)
            return;
        removeTabAt(index);
    }

    public LogSetDataViewPanel getLogSetDataViewPanel(){
        Component component = getComponentAt(getSelectedIndex());
        if(!(component instanceof LogSetTabContentsPanel)){
            return null;
        }
        LogSetTabContentsPanel logSetTabContentsPanel = (LogSetTabContentsPanel) component;
       return logSetTabContentsPanel.getLogSetDataPanel().getDataViewPanel();
    }

    private int getIndexByLogSet(LogSet logSet){
        if(logSet == null){
            return -1;
        }

        for(int i=0; i< super.getTabCount(); i++){
            Component component = super.getTabComponentAt(i);
            if(!(component instanceof LogSetTabComponent)){
                continue;
            }
            LogSetTabComponent logSetTab = (LogSetTabComponent) component;
            if(logSet.equals(logSetTab.getLogSet()))
                return i;
        }
        return -1;
    }
}
