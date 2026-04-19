package com.apibility.ui.workspace.logset.mapping;

import com.apibility.Main;
import com.apibility.dto.ColumnTypeEnum;
import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetColumn;
import com.apibility.service.ProjectService;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.utils.components.JDialogWithEsc;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

public class MappingDialog extends JDialogWithEsc {
    private LogSet  logSet;
    private DefaultTableModel model;
    private JTable table;


    public MappingDialog(LogSet logSet) {
        super(Main.getMainFrame());
        this.logSet = logSet;
        setLayout(new BorderLayout());
        constructDialog();
        setSize(400,300);
    }

    private void constructDialog() {
        model = new DefaultTableModel();
        table = new JTable(model);
        addColumnHeaders();
        addData();

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(getTableManagementButtonsPanel(), BorderLayout.EAST);
        add(getDialogButtonsPanel(), BorderLayout.SOUTH);
        specifyCellEditorForType();

    }

    private void addColumnHeaders(){
        model.addColumn("Column name");
        model.addColumn("Type");
        model.addColumn("Custom regexp format");
    }

    private void addData(){
        java.util.List<LogSetColumn> columnList = logSet.getColumnsList();
        if(columnList == null || columnList.isEmpty())
            return;
        for(LogSetColumn column : columnList){
            model.addRow(new Object[]{column.getName(), column.getType(),column.getFormat() });
        }

    }

    private void specifyCellEditorForType(){
        JComboBox<String> comboBox = new JComboBox<>();
        for(ColumnTypeEnum value : ColumnTypeEnum.values()){
            comboBox.addItem(value.name());
        }
        table.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(comboBox));
    }

    private JPanel getTableManagementButtonsPanel(){
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JButton addMapping = new JButton("Add");
        addMapping.addActionListener(event->{
            model.addRow(new Object[]{"", "", ""});
            table.repaint();
            table.updateUI();
        });
        panel.add(addMapping);

        JButton deleteMapping =  new JButton("Delete");
        deleteMapping.addActionListener( event ->{
            int row = table.getSelectedRow();
            if(row == -1)
                return;

            model.removeRow(row);
        });
        panel.add(deleteMapping);
        return panel;
    }

    private JPanel getDialogButtonsPanel(){
        JPanel panel =  new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        JButton ok = new JButton("OK");

        ok.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               storeMapping();
               dispose();
            }
        });

        panel.add(ok);

        JButton cancel = new JButton("Cancel");
        cancel.addActionListener(e -> {
            dispose();
        });
        panel.add(cancel);

        return panel;
    }

    private void storeMapping(){
        logSet.clearLogSetColumn();
        try {
            Vector<Vector> data = model.getDataVector();
            for(Vector vector : data){
                LogSetColumn logSetColumn =  new LogSetColumn();
                logSetColumn.setName(vector.get(0).toString());
                logSetColumn.setType(ColumnTypeEnum.valueOf(vector.get(1).toString()));
                logSetColumn.setFormat(vector.get(2).toString());
                logSet.addLogSetColumn(logSetColumn);

            }
            ProjectService.getInstance().saveProject();
        } catch (IllegalArgumentException e) {
            UIUtils.displayErrorDialog("Incorrect data in the mapping table");
            e.printStackTrace();
        } catch (Throwable throwable) {
            UIUtils.displayErrorDialog("Project can not be saved");
            throwable.printStackTrace();
        }
    }

}
