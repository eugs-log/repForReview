package com.apibility.ui;

import com.apibility.ui.project.ProjectTreeUI;
import com.apibility.ui.toolbar.MainToolbar;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.workspace.WorkspaceTabbedPane;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() throws HeadlessException {
         setTitle("LogAnalyzer");
         setIconImage(UIUtils.getImage("/com/apibility/icons/LogAnalyzerMainIcon.png").getImage());

         setJMenuBar(new MainMenuBar());
         setLayout(new BorderLayout());
         add(new MainToolbar(), BorderLayout.NORTH);
         setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void addWorkspaceTabbedPane(){
        WorkspaceTabbedPane pane = WorkspaceTabbedPane.getWorkspaceTabbedPane();
        super.add(pane, BorderLayout.CENTER);
        repaint();
        pane.updateUI();
    }

    public void removeWorkspaceTabbedPane(){
        remove(WorkspaceTabbedPane.getWorkspaceTabbedPane());
    }

    public void addTree(ProjectTreeUI tree){
        JSplitPane splitPane = new JSplitPane();
        JScrollPane pane =  new JScrollPane(tree);
        add(pane, BorderLayout.WEST);
        removeWorkspaceTabbedPane();
        revalidate();
        tree.setPreferredSize(null);
        repaint();
    }
}
