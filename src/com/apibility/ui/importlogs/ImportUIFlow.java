package com.apibility.ui.importlogs;

import com.apibility.Main;
import com.apibility.processes.IProcessConstants;
import com.apibility.processes.IProcessProgressListener;
import com.apibility.processes.IProcesses;
import com.apibility.processes.ProcessExecutionException;
import com.apibility.ui.utils.MapContainer;
import com.apibility.ui.utils.components.JDialogWithEsc;
import com.apibility.ui.wizard.IWizardPanel;
import com.apibility.ui.wizard.WizardDialog;

import java.util.LinkedList;

public class ImportUIFlow  {
    private ImportLogsFoldersScreen importLogsFoldersScreen = null;
    private static final ImportUIFlow instance = new ImportUIFlow();

    private ImportUIFlow(){

    }

    public static ImportUIFlow getInstance(){
        return instance;
    }


    public void importLogs(){
        JDialogWithEsc dialog= new JDialogWithEsc(Main.getMainFrame(), "Import logs");
        importLogsFoldersScreen = new ImportLogsFoldersScreen(dialog);
        dialog.add(importLogsFoldersScreen);
        dialog.setSize(450, 180);
        dialog.setVisible(true);
    }

    public void startImport(IProcessProgressListener progressListener){
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    MapContainer values = new MapContainer();
                    values.putAll(importLogsFoldersScreen.getValues());
                    IProcesses.LOG_FILE_ANALYSIS.process(values, progressListener);

                    IProcesses.META_IMPORT_PROCESS.process(values, progressListener);
                    progressListener.processFinished();
                } catch (ProcessExecutionException  e) {
                    e.printStackTrace();
                }
            }
        });

        thread.start();

    }
}
