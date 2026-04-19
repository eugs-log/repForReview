package com.apibility.ui.actions.toolbar;

import com.apibility.ui.actions.LogSetDependentAction;
import com.apibility.ui.importlogs.ImportUIFlow;

import java.awt.event.ActionEvent;

public class ImportDataAction extends LogSetDependentAction {

    public ImportDataAction() {
        super("Import", "Import.png");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ImportUIFlow.getInstance().importLogs();
    }


    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
