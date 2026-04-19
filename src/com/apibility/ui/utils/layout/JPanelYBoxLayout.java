package com.apibility.ui.utils.layout;

import javax.swing.*;

public class JPanelYBoxLayout extends JPanel {

    public JPanelYBoxLayout() {
        super();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }
}
