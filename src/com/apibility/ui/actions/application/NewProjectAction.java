package com.apibility.ui.actions.application;

import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.menu.project.newproject.NewProjectDialog;
import com.apibility.ui.utils.UIUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class NewProjectAction   extends LogAnalyzerAction {

    public NewProjectAction() {

//        super("New Project", new ImageIcon("com/apibility/icons/NewProject.png"));
        super("New Project", "NewProject1.png");

    }



    @Override
    public void actionPerformed(ActionEvent e) {
        new NewProjectDialog().setVisible(true);
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
