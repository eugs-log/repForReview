package com.apibility.ui.menu.project.myproject;

import com.apibility.Main;
import com.apibility.ui.utils.components.JDialogWithEsc;
import com.apibility.ui.utils.layout.FormBuilder;

import javax.swing.*;

public class MyProjectDialog extends JDialogWithEsc {
    private JTextField textField;

    public MyProjectDialog() {
        super(Main.getMainFrame(), "My Project");
        constructDialog();
        setSize(400, 150);
        setModal(true);
    }

    private void constructDialog() {
        FormBuilder formBuilder = new FormBuilder(getContentPane());
        textField = new JTextField(20);

        formBuilder.addRow(new JLabel("Name"), textField)
                .addButtonRow(getOKButton(), getCancelButton());
        getContentPane().validate();
    }

    private JButton getOKButton() {
        JButton okButton = new JButton("OK");
        okButton.addActionListener(event -> dispose());
        return okButton;
    }

    private JButton getCancelButton() {
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(event -> dispose());
        return cancelButton;
    }

    public String getText() {
        return textField != null ? textField.getText() : "";
    }
}
