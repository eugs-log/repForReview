package com.apibility.ui.menu.project.newproject;

import com.apibility.Main;
import com.apibility.dto.Project;
import com.apibility.service.ProjectService;
import com.apibility.ui.project.ProjectTreeUI;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.utils.components.JDialogWithEsc;
import com.apibility.ui.utils.layout.FormBuilder;

import javax.swing.*;
import java.io.File;

public class NewProjectDialog extends JDialogWithEsc {
    private JFileChooser fileChooser;
    private File selectedPath;
    private JTextField projectName;

    public NewProjectDialog() {
        super(Main.getMainFrame(), "New Project");
        constructDialog();
        setSize(400,150);
        setModal(true);
    }

    private void constructDialog(){
        FormBuilder formBuilder = new FormBuilder(getContentPane());
        projectName = new JTextField();

        formBuilder.addRow(new JLabel("Project name"), projectName).
                addRow(new JLabel("Folder"), getPathTextField()).
                addButtonRow(getOKButton(), getCancelButton());
        getContentPane().validate();
    }

    private JPanel getPathTextField(){
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        UIUtils.setSize(panel, 100,300);

        JTextField pathTextField = new JTextField();
        panel.add(pathTextField);

        fileChooser = new JFileChooser();
        JButton pathButton = new JButton("...");
        panel.add(pathButton);
        pathButton.addActionListener(event -> {
            fileChooser.setDialogTitle("Choose directory");
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int result = fileChooser.showOpenDialog(this);
            if(result ==  JFileChooser.APPROVE_OPTION){
                selectedPath = fileChooser.getSelectedFile();
                pathTextField.setText(selectedPath.getAbsolutePath());
            }
        });

        return panel;
    }

    private JButton getOKButton(){
        JButton okButton = new JButton("OK");
        okButton.addActionListener(event -> {
            boolean result = validateForm();
            if(!result){
                UIUtils.displayErrorDialog("Not all fields are filled.");
                return;
            }
            Project project = new Project();
            project.setName(this.projectName.getText());
            project.setProjectPath(selectedPath.getAbsolutePath());
            try {
                ProjectService.getInstance().saveProject(project);
                Main.setProject(project);
                this.dispose();
                ProjectTreeUI.display();
            } catch (Throwable e) {
                JOptionPane.showMessageDialog(Main.getMainFrame(), "Project can not be saved");
                e.printStackTrace();
            }

        });
        return okButton;
    }

    private JButton getCancelButton(){
        JButton cancel  = new JButton("Cancel");
        cancel.addActionListener(event -> {dispose();});
        return cancel;
    }

    private boolean validateForm(){
        if(this.projectName.getText() == null){
            return false;
        }
        if(this.selectedPath == null){
            return false;
        }
        return true;
    }

}
