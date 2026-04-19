package com.apibility.ui.menu;

import com.apibility.ui.actions.LogAnalyzerActions;

import javax.swing.*;


public class FileMenu extends JMenu {

    public FileMenu() {
       super("File");
       constructMenu();
    }

    private void constructMenu(){
        this.add(LogAnalyzerActions.NEW_PROJECT_ACTION);
        this.add(LogAnalyzerActions.LOAD_PROJECT_ACTION);
        this.add(LogAnalyzerActions.MY_PROJECT_ACTION);
    }


}
