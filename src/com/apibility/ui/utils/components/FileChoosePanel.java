package com.apibility.ui.utils.components;

import javax.swing.*;
import java.io.File;

public class FileChoosePanel extends JPanel {

    JFileChooser fileChooser = null;
    File selectedPath = null;
    JTextField pathTextField = null;
    JButton pathButton = null;

    public FileChoosePanel(String initialPath) {
        super();
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));

        pathTextField = new JTextField(initialPath);
        add(pathTextField);

        fileChooser = new JFileChooser(initialPath);
        pathButton = new JButton("...");
        add(pathButton);
        pathButton.addActionListener(event -> {
            fileChooser.setDialogTitle("Choose project file");

            int result = fileChooser.showOpenDialog(this);
            if(result ==  JFileChooser.APPROVE_OPTION){
                selectedPath = fileChooser.getSelectedFile();
                pathTextField.setText(selectedPath.getAbsolutePath());
            }
        });
    }

    public void setEditableMode(boolean isEditable){
        fileChooser.setEnabled(isEditable);
        pathTextField.setEnabled(isEditable);
        pathButton.setEnabled(isEditable);

    }

    public void setOnlyDirectoriesMode(){
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
    }

    public String getSelectedPath(){
        return pathTextField.getText();
    }

    public void setMultiselectionEnabled(){
        fileChooser.setMultiSelectionEnabled(true);
    }
}
