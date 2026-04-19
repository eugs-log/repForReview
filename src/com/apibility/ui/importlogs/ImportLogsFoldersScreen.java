package com.apibility.ui.importlogs;

import com.apibility.dto.LogSet;
import com.apibility.exceptions.LogAnalyzerException;
import com.apibility.processes.IProcessConstants;
import com.apibility.processes.IProcessProgressListener;
import com.apibility.service.LogSetService;
import com.apibility.service.ProjectService;
import com.apibility.ui.ApplicationContext;
import com.apibility.ui.utils.components.FileChoosePanel;
import com.apibility.ui.utils.components.JDialogWithEsc;
import com.apibility.ui.utils.layout.FormBuilder;
import com.apibility.ui.wizard.IWizardPanel;
import com.apibility.ui.wizard.WizardValidationException;
import org.apache.commons.lang3.StringUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class ImportLogsFoldersScreen extends JPanel implements IWizardPanel {
    LogSet logSet = ApplicationContext.getInstance().getActiveLogSet();
    FileChoosePanel oneFileChoosePanel = new FileChoosePanel(logSet.getPathToLogFile());
    JProgressBar progressBar = new JProgressBar();
    JLabel progressBarLabel = new JLabel("");
    JButton cancelButton = null;
    JDialog dialog = null;

    public ImportLogsFoldersScreen(JDialog dialog) {
        super();
        if(logSet == null)
            return;

        this.dialog = dialog;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        addOneFilePanel();
    }

    private void startImport(){
        ImportUIFlow.getInstance().startImport(new IProcessProgressListener() {
            @Override
            public void percentageCompleted(String processLabel, int percentageCompletion) {
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        progressBarLabel.setText(processLabel);
                        progressBarLabel.setVisible(true);
                        progressBar.setValue(percentageCompletion);
                    }
                });
            }

            @Override
            public void processFinished() {
                SwingUtilities.invokeLater(() -> {
                    progressBarLabel.setText("Import is completed");
                    cancelButton.setText("Close");
                    progressBar.setVisible(false);
                });
            }
        });
    }

    private void addOneFilePanel() {
        oneFileChoosePanel.setMultiselectionEnabled();
        JButton startProcess = new JButton("Start import");
        cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());
        JPanel panel = new JPanel();
        FormBuilder builder = new FormBuilder(panel);
        builder.setFirstColumnWidth(130);
        builder.addRow(new JLabel("File to import"), oneFileChoosePanel);
        builder.addRow(progressBarLabel, progressBar);
        progressBar.setVisible(false);
        builder.addButtonRow(cancelButton, startProcess);
        add(panel);

        startProcess.addActionListener(e->{
            progressBar.setVisible(true);
            int variant = JOptionPane.showConfirmDialog(dialog, "Do you want to proceed. " +
                    "Choosing continue it will be deleted all data in '"+logSet.getName()+"' log set.",  "Warning", JOptionPane.YES_NO_OPTION );
            if(variant == 0){
                try {
                    progressBar.setVisible(true);
                    LogSetService.getInstance().dropCurrentData(logSet);
                    startProcess.setEnabled(false);
                    startImport();
                } catch (LogAnalyzerException ex) {
                    ex.printStackTrace();
                }
            }
        });

    }


    @Override
    public JPanel getPanel() {
        return this;
    }

    @Override
    public void storeState() {
        LogSet logSet = ApplicationContext.getInstance().getActiveLogSet();
        if(logSet == null){
            return;
        }
        logSet.setPathToLogFile(oneFileChoosePanel.getSelectedPath());
        try {
            ProjectService.getInstance().saveProject();

        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override
    public void restoreState() {

    }

    public void validateInput() throws WizardValidationException {
        if(StringUtils.isEmpty(oneFileChoosePanel.getSelectedPath())){
            throw new WizardValidationException("Path to file can not be empty");
        }
        if(!new File(oneFileChoosePanel.getSelectedPath()).isFile()){
            throw new WizardValidationException("Specified file does not exist");
        }
    }

    @Override
    public Map<String, Object> getValues() {
        Map<String, Object> vals = new HashMap<>();
        vals.put(IProcessConstants.IMPORT_FILE_LOCATION, oneFileChoosePanel.getSelectedPath());
        return vals;
    }
}
