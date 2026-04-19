package com.apibility.ui.utils.components;

import com.apibility.ui.utils.UIUtils;

import javax.swing.*;

public class JButtonWithIcon extends JButton {

    public JButtonWithIcon(String text, String iconName) {
        super(text, UIUtils.getStandardIcon(iconName));
    }
}
