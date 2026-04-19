package com.apibility.models.project;

import com.apibility.dto.LogSet;

import javax.swing.tree.DefaultMutableTreeNode;

public class LogSetTreeNode extends DefaultMutableTreeNode {

    private LogSet logSet;

    public LogSetTreeNode(LogSet logSetName) {
        super(logSetName.getName());
        this.logSet = logSetName;
    }

    public LogSet getLogSet(){
        return this.logSet;
    }
}
