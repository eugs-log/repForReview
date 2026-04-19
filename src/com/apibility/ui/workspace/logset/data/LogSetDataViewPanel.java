package com.apibility.ui.workspace.logset.data;

import com.apibility.Main;
import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetEntry;
import com.apibility.ui.workspace.logset.data.datamodel.LogSetUITableDataModel;
import com.apibility.ui.workspace.logset.data.dialogs.ValueViewDataDialog;
import org.jdesktop.swingx.JXTable;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.TableColumnModelEvent;
import javax.swing.event.TableColumnModelListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Vector;

public class LogSetDataViewPanel extends JPanel {
    private JXTable table;
    private JScrollPane scrollPane;
    private LogSet logSet;

    public LogSetDataViewPanel(LogSet logSet) {
        this.logSet = logSet;
        table = new JXTable(3,5);

        setLayout(new BorderLayout());
        scrollPane = new JScrollPane(table);
        add(scrollPane,  BorderLayout.CENTER);
    }


    public void replaceData(List<LogSetEntry> data){
        remove(scrollPane);
        table = new JXTable();
        table.setColumnControlVisible(true);
        table.getColumnModel().addColumnModelListener(new ThisTableColumnModelListener());
        table.addMouseListener(new MouseAdapter() {


            @Override
            public void mousePressed(MouseEvent e) {
            if(e.getClickCount() == 2){
                displayValue(e);
            }
            }


        });

        LogSetUITableDataModel model = new LogSetUITableDataModel(data, logSet);
        table.setModel(model);
        scrollPane =  new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
    }

    public List<LogSetEntry> getData(){
        if(table == null)
            return null;
        TableModel model = table.getModel();
        if(!(model instanceof LogSetUITableDataModel)){
            return null;
        }

        LogSetUITableDataModel currentModel = (LogSetUITableDataModel) table.getModel();
        return currentModel.getData();
    }

    private void displayValue(MouseEvent e){
        JXTable table = (JXTable)e.getSource();
        int row = table.rowAtPoint( e.getPoint() );
        int column = table.columnAtPoint( e.getPoint() );
        Object value = table.getValueAt(row, column);
        if(!(value instanceof String))
            return;
        new ValueViewDataDialog((String) value).setVisible(true);
    }

    public void scrollToLineNumber(int lineNumber){
        int realRowNumber = getRealRowNumber(lineNumber);
        if(realRowNumber == -1){
            JOptionPane.showMessageDialog(Main.getMainFrame(), "There is no such row in the current view", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
        table.scrollRectToVisible(table.getCellRect(lineNumber, 0, true));
    }

    private int getRealRowNumber(int originalRowNumber){
        DefaultTableModel  dtm = (DefaultTableModel) table.getModel();
        Vector<Vector> data = dtm.getDataVector();
        for(int i=0; i< data.size(); i++){
            Vector row = data.get(i);
            String value = (String) row.get(0);
            if(value.equals(""+originalRowNumber)){
                return i;
            }

        }
        return -1;
    }

    private class  ThisTableColumnModelListener implements TableColumnModelListener {
        @Override
        public void columnAdded(TableColumnModelEvent e) {
            //todo save then and prepare for column state save in logset data table
        }

        @Override
        public void columnRemoved(TableColumnModelEvent e) {
            //todo save then and prepare for column state save in logset data table
        }

        @Override
        public void columnMoved(TableColumnModelEvent e) {

        }

        @Override
        public void columnMarginChanged(ChangeEvent e) {

        }

        @Override
        public void columnSelectionChanged(ListSelectionEvent e) {

        }

    }


}
