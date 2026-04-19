package com.apibility.ui.actions;

import com.apibility.ui.actions.analysis.ExceptionsDataAction;
import com.apibility.ui.actions.analysis.LogSetStatisticsAction;
import com.apibility.ui.actions.analysis.LogicsWorkflowAction;
import com.apibility.ui.actions.application.LoadProjectAction;
import com.apibility.ui.actions.application.MyProjectAction;
import com.apibility.ui.actions.application.NewProjectAction;
import com.apibility.ui.actions.menu.*;
import com.apibility.ui.actions.toolbar.ExportAction;
import com.apibility.ui.actions.toolbar.ImportDataAction;

public interface LogAnalyzerActions {

    public static final LogAnalyzerAction NEW_PROJECT_ACTION = new NewProjectAction();
    public static final LogAnalyzerAction LOAD_PROJECT_ACTION = new LoadProjectAction();
    public static final LogAnalyzerAction MY_PROJECT_ACTION = new MyProjectAction();

    public static final LogAnalyzerAction IMPORT_FROM_CLIPBOARD_ACTION = new ImportFromClipboardAction();
    public static final LogAnalyzerAction NEW_LOGSET_ACTION = new NewLogSetAction();
    public static final LogAnalyzerAction DELETE_LOGSET_ACTION = new DeleteLogSetAction();

    public static final LogAnalyzerAction CLONE_LOGSET_ACTION = new CloneLogSetAction();
    public static final LogAnalyzerAction RENAME_LOGSET_ACTION = new RenameLogSetAction();
    public static final LogAnalyzerAction IMPORT_DATA_ACTION =  new ImportDataAction();
    public static final LogAnalyzerAction EXPORT_DATA_ACTION = new ExportAction();
    public static final LogAnalyzerAction SAVE_CURRENT_SET_DATA_AS = new SaveCurrentSetDataAction();


    public static final LogAnalyzerAction EXCEPTIONS_DATA_ACTION = new ExceptionsDataAction();
    public static final LogAnalyzerAction STATISTICS_ACTION = new LogSetStatisticsAction();
    public static final LogAnalyzerAction LOGICS_FLOW_ANALYSIS_ACTION = new LogicsWorkflowAction();



//    public static final LogAnalyzerAction DELETE_LOGSET_DATA_ACTION  = new DeleteDataAction();
}
