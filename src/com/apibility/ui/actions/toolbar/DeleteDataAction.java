package com.apibility.ui.actions.toolbar;

import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.project.ProjectTreeUI;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class DeleteDataAction extends LogAnalyzerAction {

    public DeleteDataAction() {
        super("Delete Data");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("hooray delete");
    }

    @Override
    public boolean isEnabled() {
        return ProjectTreeUI.getProjectTree().isInited();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }


}
