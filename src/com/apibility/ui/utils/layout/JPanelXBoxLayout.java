package com.apibility.ui.utils.layout;

import javax.swing.*;

public class JPanelXBoxLayout extends JPanel {

    public JPanelXBoxLayout() {
        super();
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
    }
}
