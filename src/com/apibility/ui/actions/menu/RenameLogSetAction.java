package com.apibility.ui.actions.menu;

import com.apibility.ui.actions.LogAnalyzerAction;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class RenameLogSetAction extends LogAnalyzerAction {
    public RenameLogSetAction() {
        super("Rename");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       String data =  JOptionPane.showInputDialog("Rename node");
       System.out.println("here");
    }
}
