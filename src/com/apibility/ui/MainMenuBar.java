package com.apibility.ui;

import com.apibility.ui.menu.FileMenu;
import com.apibility.ui.menu.analysis.AnalysisMenu;
import com.apibility.ui.menu.logset.LogSetMenu;

import javax.swing.*;

public class MainMenuBar extends JMenuBar {

    public MainMenuBar() {
        constructMenu();
    }

    private void constructMenu() {
        add(new FileMenu());
        add(new LogSetMenu());
        add(new AnalysisMenu());
    }


}
