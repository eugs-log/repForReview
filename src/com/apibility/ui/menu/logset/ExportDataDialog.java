package com.apibility.ui.menu.logset;


import com.apibility.Main;
import com.apibility.dto.LogSetEntry;
import com.apibility.dto.Project;
import com.apibility.ui.project.ProjectTreeUI;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.utils.components.JDialogWithEsc;
import com.apibility.ui.utils.layout.FormBuilder;
import com.apibility.ui.workspace.WorkspaceTabbedPane;
import com.google.gson.Gson;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;
import java.nio.file.Files;
import java.util.List;

public class ExportDataDialog extends JDialogWithEsc {
    private JFileChooser fileChooser;
    private File selectedPath;

    public ExportDataDialog() {
        super(Main.getMainFrame(), "Export current data");
        constructDialog();
        setSize(400,150);
        setModal(true);

    }

    private void constructDialog() {
        FormBuilder formBuilder = new FormBuilder(getContentPane());
        formBuilder.addRow(new JLabel("Export path"), getPathTextField()).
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
        fileChooser.setDialogType(JFileChooser.SAVE_DIALOG);
        fileChooser.setSelectedFile(new File("export.csv"));
        FileNameExtensionFilter csvFilterTxt = new FileNameExtensionFilter("CSV Files (*.csv)", "csv");
        fileChooser.addChoosableFileFilter(csvFilterTxt);
        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.setFileFilter(csvFilterTxt);

        panel.add(pathButton);
        pathButton.addActionListener(event -> {
            fileChooser.setDialogTitle("Choose file to save");


            int result = fileChooser.showOpenDialog(this);
            if(result ==  JFileChooser.APPROVE_OPTION){
                selectedPath = fileChooser.getSelectedFile();
                if(selectedPath == null || selectedPath.getAbsolutePath().isEmpty())                {
                    UIUtils.displayErrorDialog("File name can't be empty");
                }
                pathTextField.setText(selectedPath.getAbsolutePath());
            }
        });

        return panel;
    }


    private JButton getOKButton(){
        JButton okButton = new JButton("OK");
        okButton.addActionListener(event -> {
            String csvFilePath =  selectedPath.getAbsolutePath();
            if(csvFilePath.isEmpty()){
                return;
            }

            List<LogSetEntry> currentData =  WorkspaceTabbedPane.getWorkspaceTabbedPane().getLogSetDataViewPanel().getData();
            if(currentData == null){
                UIUtils.displayErrorDialog("Log set data is empty. Can not continue.");
                return;
            }
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFilePath))) {
                // Write employee data
                for (LogSetEntry row : currentData) {
                    writer.write(row.toSCVRow()+ row.getMessageValue()+","+
                            row.getDateOfImport()+","+row.getSourceFile()+"\n");
                }

            } catch (IOException e) {
                System.err.println("Error writing CSV file: " + e.getMessage());
            }

            dispose();
            UIUtils.displayInfoDialog("Export is completed", "Status");

        });
        return okButton;
    }

    private JButton getCancelButton(){
        JButton cancel  = new JButton("Cancel");
        cancel.addActionListener(event -> {dispose();});
        return cancel;
    }
}

