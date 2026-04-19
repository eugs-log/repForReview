package com.apibility.ui.utils.components;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JButtonWithActionListener extends JButton {

    public JButtonWithActionListener() {
        super();
        addListener();
    }

    public JButtonWithActionListener(Icon icon) {
        super(icon);
        addListener();
    }

    public JButtonWithActionListener(String text) {
        super(text);
        addListener();
    }

    public JButtonWithActionListener(Action a) {
        super(a);
        addListener();
    }

    public JButtonWithActionListener(String text, Icon icon) {
        super(text, icon);
        addListener();
    }

    private void addListener(){
        addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButtonWithActionListener.this.actionPerformed(e);
            }
        });
    }

    public void actionPerformed(ActionEvent e){

    }
}
