package com.apibility;

import com.apibility.dto.Project;
import com.apibility.ui.MainFrame;
import com.apibility.ui.MainMenuBar;


public class Main {

    private static MainFrame mainFrame;
    private static Project project;

    public static void main(String[] args) {
        mainFrame = new MainFrame();

        mainFrame.setSize(700,400);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

    public static Project getProject() {
        return project;
    }

    public static void setProject(Project projectVal) {
        project = projectVal;
    }

    public static MainFrame getMainFrame(){
        return mainFrame;
    }
}
