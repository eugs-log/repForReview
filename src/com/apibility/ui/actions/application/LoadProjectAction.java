package com.apibility.ui.actions.application;

import com.apibility.ui.actions.LogAnalyzerAction;
import com.apibility.ui.menu.project.loadproject.LoadProjectDialog;
import com.apibility.ui.utils.UIUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class LoadProjectAction extends LogAnalyzerAction {

    public LoadProjectAction() {
        super("Load Project", "LoadProject1.png" );
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      new LoadProjectDialog().setVisible(true);
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }

}
