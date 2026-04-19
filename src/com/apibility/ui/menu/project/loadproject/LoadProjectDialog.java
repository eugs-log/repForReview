package com.apibility.ui.menu.project.loadproject;

import com.apibility.Main;
import com.apibility.dto.Project;
import com.apibility.ui.project.ProjectTreeUI;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.utils.components.JDialogWithEsc;
import com.apibility.ui.utils.layout.FormBuilder;
import com.google.gson.Gson;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;

public class LoadProjectDialog extends JDialogWithEsc {
    private JFileChooser fileChooser;
    private File selectedPath;

    public LoadProjectDialog() {
        super(Main.getMainFrame(), "Load Project");
        constructDialog();
        setSize(400,150);
        setModal(true);
    }

    private void constructDialog() {
        FormBuilder formBuilder = new FormBuilder(getContentPane());
        formBuilder.addRow(new JLabel("Project"), getPathTextField()).
                addButtonRow( getCancelButton(), getOKButton());
        pack();

    }


    private JPanel getPathTextField(){
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        JTextField pathTextField = new JTextField();
        panel.add(pathTextField);

        fileChooser = new JFileChooser("c:/tmp/lanalyzer");
        JButton pathButton = new JButton("...");
        panel.add(pathButton);
        pathButton.addActionListener(event -> {
            fileChooser.setDialogTitle("Choose project file");
//            fileChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
            FileNameExtensionFilter csvFilterTxt = new FileNameExtensionFilter("Log Analyzer files (*.la)", "la");
            fileChooser.addChoosableFileFilter(csvFilterTxt);
            fileChooser.setAcceptAllFileFilterUsed(false);
            // Set a default filter if desired
            fileChooser.setFileFilter(csvFilterTxt);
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

            Reader reader = null;
            try {
                reader = Files.newBufferedReader(selectedPath.toPath());
                Project project = new Gson().fromJson(reader, Project.class);
                Main.setProject(project);
                this.dispose();
                ProjectTreeUI.display();

            } catch (IOException e) {
                UIUtils.displayErrorDialog("Project can't be loaded");
                e.printStackTrace();
            }

            // convert a JSON string to a User object


//            boolean result = validateForm();
//            if(!result){
//                JOptionPane.showMessageDialog( this,
//                        "Not all fields are filled.",
//                        "Error",
//                        JOptionPane.ERROR_MESSAGE);
//                return;
//            }
//            Project project = new Project();
//            project.setName(this.projectName.getText());
//            project.setProjectPath(selectedPath.getAbsolutePath());
//            try {
//                ProjectService.getInstance().saveProject(project);
//                Main.setProject(project);
//                this.dispose();
//                ProjectTree.display();
//            } catch (Throwable e) {
//                JOptionPane.showMessageDialog(Main.getMainFrame(), "Project can not be saved");
//                e.printStackTrace();
//            }

        });
        return okButton;
    }

    private JButton getCancelButton(){
        JButton cancel  = new JButton("Cancel");
        cancel.addActionListener(event -> {dispose();});
        return cancel;
    }
}
