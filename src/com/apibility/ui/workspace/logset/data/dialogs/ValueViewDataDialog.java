package com.apibility.ui.workspace.logset.data.dialogs;

import com.apibility.Main;
import com.apibility.ui.utils.components.JDialogWithEsc;
import org.jdesktop.swingx.JXEditorPane;
import org.jdesktop.swingx.SearchFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ValueViewDataDialog extends JDialogWithEsc {

    public ValueViewDataDialog(String value) {
        super(Main.getMainFrame());
        constructDialog(value);
    }

    private void constructDialog(String value) {
        setSize(650,400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JXEditorPane area = new JXEditorPane();
        area.setText(value);
        SearchFactory.getInstance().setCustomDialog(this);
        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);
    }
}
