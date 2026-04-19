package com.apibility.ui.utils.layout;

import com.apibility.ui.utils.UIUtils;

import javax.swing.*;
import java.awt.*;

public class FormBuilder {
    Container panelToBuild;
    int firstColumnWidth = 90;

    public FormBuilder(Container panel){
        panelToBuild = panel;
        panelToBuild.setLayout(new BoxLayout(panelToBuild, BoxLayout.Y_AXIS));
    }

    public FormBuilder addRow(JComponent component1, JComponent component2){
        UIUtils.setSize(component1,  25, firstColumnWidth);
        UIUtils.setSize(component2, 25, 180);
        panelToBuild.add(Box.createRigidArea(new Dimension(15, 10)));
        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        panel.add(component1);
        panel.add(Box.createRigidArea(new Dimension(15,10)));
        panel.add(component2);
        panelToBuild.add(panel);
        return this;
    }

    public FormBuilder addRow(JComponent component){
        return addRow(component, new JPanel());
    }


    public FormBuilder addButtonRow(JComponent component1, JComponent component2){
        panelToBuild.add(Box.createRigidArea(new Dimension(15, 30)));
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(Box.createHorizontalGlue());
        panel.add(component1);
        panel.add(Box.createRigidArea(new Dimension(10,10)));
        panel.add(component2);
        panel.add(Box.createRigidArea(new Dimension(15,10)));
        panelToBuild.add(panel);
        return this;
    }

    public void setFirstColumnWidth(int width){
        this.firstColumnWidth = width;
    }

}
