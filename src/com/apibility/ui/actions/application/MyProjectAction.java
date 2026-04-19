package com.apibility.ui.actions.application;

import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.menu.project.myproject.MyProjectDialog;

import java.awt.event.ActionEvent;

public class MyProjectAction extends LogAnalyzerAction {

    public MyProjectAction() {
        super("My Project");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        MyProjectDialog dialog = new MyProjectDialog();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
}
