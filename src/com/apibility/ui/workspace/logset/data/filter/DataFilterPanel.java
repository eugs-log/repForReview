package com.apibility.ui.workspace.logset.data.filter;

import com.apibility.dto.LogSet;
import com.apibility.dto.LogSetColumn;
import com.apibility.dto.LogSetEntry;
import com.apibility.dto.filter.DBFilterConditionData;
import com.apibility.service.LogSetService;
import com.apibility.ui.utils.FilterUtils;
import com.apibility.ui.utils.TimeUtils;
import com.apibility.ui.utils.UIUtils;
import com.apibility.ui.utils.components.JButtonWithActionListener;
import com.apibility.ui.utils.components.JComboBoxForColumn;
import com.apibility.ui.utils.components.JTextFieldForColumn;
import com.apibility.ui.utils.components.JTextFieldWithEnterListener;
import com.apibility.ui.utils.layout.JPanelXBoxLayout;
import com.apibility.ui.utils.layout.JPanelYBoxLayout;
import com.apibility.ui.workspace.logset.data.LogSetDataViewPanel;
import com.github.lgooddatepicker.components.DatePickerSettings;
import com.github.lgooddatepicker.components.DateTimePicker;
import com.github.lgooddatepicker.components.TimePickerSettings;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.List;
import java.util.function.Predicate;

public class DataFilterPanel extends JPanel {

    private LogSet logSet;
    private List<LogSetEntry> data;
    private List<Component> dataCombos;
    private JTextFieldForColumn messageTextField;
    private JTextFieldWithEnterListener excludeWordsTextField;
    private LogSetDataViewPanel dataViewPanel;
    private JPanelYBoxLayout filterComponentsPanel;
    private DateTimePicker fromDTP;
    private DateTimePicker toDTP;
    private List<LogSetColumn> columnList;

    public DataFilterPanel(LogSetDataViewPanel viewPanel) {
        super();
        setBorder(BorderFactory.createTitledBorder("Filter"));

        this.dataViewPanel = viewPanel;
        filterComponentsPanel = new JPanelYBoxLayout();
        setLayout(new BorderLayout());
    }

    private void constructPanel() {
        removeAll();

        dataCombos = new ArrayList<>();
        columnList =  this.logSet.getColumnsList();
        filterComponentsPanel.add(getPanelForTimestampAndMessageComponents());


        filterComponentsPanel.add(getCombosPanel());

        add(filterComponentsPanel, BorderLayout.CENTER);
        JPanelXBoxLayout buttonsPanel = new JPanelXBoxLayout();
        buttonsPanel.add(Box.createHorizontalGlue());
        buttonsPanel.add(new JButtonWithActionListener("Apply"){
            @Override
            public void actionPerformed(ActionEvent e) {
               applyFilter();
            }
        });

        buttonsPanel.add(new JButtonWithActionListener("Release"){
            @Override
            public void actionPerformed(ActionEvent e) {
                releaseAllCombos();
                releaseMessagesTextField();
                applyFilter();
            }
        });

        add(buttonsPanel, BorderLayout.SOUTH);
    }

    private JPanel getCombosPanel(){
        JPanel resultPanel = new JPanelYBoxLayout();
        int componentsCount = 0;
        JPanel panelForComboSet = new JPanelXBoxLayout();
        List<JPanel> addedPanels = new ArrayList<>();
        for(LogSetColumn column : columnList){
            if(componentsCount == 3){
                componentsCount = 0;
                panelForComboSet.add(Box.createHorizontalGlue());
                resultPanel.add(panelForComboSet);

                addedPanels.add(panelForComboSet);
                panelForComboSet = new JPanelXBoxLayout();
            }
            componentsCount++;
            panelForComboSet.add(getPanelForColumn(column));
            panelForComboSet.add(Box.createHorizontalStrut(10));
        }
        if(!addedPanels.contains(panelForComboSet)){
            panelForComboSet.add(Box.createHorizontalGlue());
            resultPanel.add(panelForComboSet);
        }

        return resultPanel;
    }

    private JPanel getPanelForTimestampAndMessageComponents(){
        JPanel panel = new JPanelXBoxLayout();
        //UIUtils.setSize(panel, 40, 800);
        //panel.setBorder(BorderFactory.createEtchedBorder());
        LogSetColumn timeStampColumn = logSet.getTimeStampColumn();
        if(timeStampColumn != null){
            JPanel timeStampPanel = getTimeStampPanel(timeStampColumn);
            panel.add(timeStampPanel);
            columnList = columnList.stream().filter(
                    ((Predicate<? super LogSetColumn>) LogSetColumn :: isTimeStampType).negate()).toList();
        }

        LogSetColumn messageColumn = logSet.getMessageColumn();
        if(messageColumn != null ){
          addMessageAndExcludeTextFields(panel, messageColumn);
        }
        return panel;
    }

    private void addMessageAndExcludeTextFields(JPanel panel, LogSetColumn messageColumn){
        messageTextField = new JTextFieldForColumn(messageColumn){
            @Override
            public void enterPressed() {
                applyFilter();
            }
        };
        panel.add(Box.createHorizontalStrut(10));
        UIUtils.setSize(messageTextField, 30, 200 );
        panel.add(new JLabel(messageColumn.getName()));
        panel.add(Box.createHorizontalStrut(10));
        panel.add(messageTextField);
        columnList = columnList.stream().filter(
                ((Predicate<? super LogSetColumn>) LogSetColumn :: isMessageType).negate()).toList();


        excludeWordsTextField = new JTextFieldWithEnterListener(){
            public void enterPressed() {
                applyFilter();
            }


        };

        UIUtils.setSize(excludeWordsTextField, 30, 200 );
        panel.add(Box.createHorizontalStrut(10));
        panel.add(new JLabel("Exclude words"));
        panel.add(Box.createHorizontalStrut(10));
        panel.add(excludeWordsTextField);
    }

    private JPanel getTimeStampPanel(LogSetColumn timeStampColumn){
        JPanel panel = new JPanelXBoxLayout();
        Date fromDate = getStartDate(timeStampColumn);
        if(fromDate == null)
            fromDate = new Date();

        Date toDate = getToDate(timeStampColumn);
        if(toDate == null)
            toDate = new Date();

        TimePickerSettings timePickerSettings = new TimePickerSettings();
        timePickerSettings.setFormatForDisplayTime("HH:mm:ss");
        timePickerSettings.setAllowEmptyTimes(false);
        timePickerSettings.setFormatForMenuTimes("HH:mm:ss");
        timePickerSettings.setDisplayToggleTimeMenuButton(false);
        Calendar fromCal = TimeUtils.getCalendar(fromDate);
        Calendar toCal = TimeUtils.getCalendar(toDate);

        DatePickerSettings fromDps = new DatePickerSettings();
        fromDps.setAllowEmptyDates(false);
        fromDps.setFormatForDatesCommonEra("yyyy/MM/dd");
        LocalDate localFromDate = LocalDate.ofInstant(fromDate.toInstant(), ZoneId.systemDefault());
        LocalDate localToDate = LocalDate.ofInstant(toDate.toInstant(), ZoneId.systemDefault());

        fromDTP = new DateTimePicker(fromDps, timePickerSettings);
        fromDTP.setDateTimeStrict(LocalDateTime.of(localFromDate.getYear(), localFromDate.getMonthValue(),
                localFromDate.getDayOfMonth(), fromCal.get(Calendar.HOUR_OF_DAY), fromCal.get(Calendar.MINUTE),0));
        fromDps.setDateRangeLimits(localFromDate, localToDate);


        UIUtils.setPreferredHeight(fromDTP, 25);
        panel.add(new JLabel("From: "));
        panel.add(Box.createHorizontalStrut(10));
        panel.add(fromDTP);
        panel.add(Box.createHorizontalStrut(10));

        DatePickerSettings toDps = new DatePickerSettings();
        toDps.setAllowEmptyDates(false);
        toDps.setFormatForDatesCommonEra("yyyy/MM/dd");

        toDTP = new DateTimePicker(toDps, timePickerSettings);
        toDps.setDateRangeLimits(localFromDate, localToDate);
        toDTP.setDateTimeStrict(LocalDateTime.of(localToDate.getYear(), localToDate.getMonthValue(),
                localToDate.getDayOfMonth(), toCal.get(Calendar.HOUR_OF_DAY), toCal.get(Calendar.MINUTE)+1,0));
        UIUtils.setPreferredHeight(toDTP, 25);


        panel.add(new JLabel("To:"));
        panel.add(Box.createHorizontalStrut(10));
        panel.add(toDTP);
        return panel;
    }

    private Date getToDate(LogSetColumn column) {
        return LogSetService.getInstance().getEndLogSetDate(logSet.getDbTable(), column);
    }

    private Date getStartDate(LogSetColumn column) {
        return LogSetService.getInstance().getStartLogSetDate(logSet.getDbTable(), column);
    }

    private void applyFilter(){
        DBFilterConditionData conditionData = FilterUtils.convert(dataCombos);
        conditionData.addCondition(messageTextField.getColumn(), messageTextField.getText());
        conditionData.setDateFrom(fromDTP.getDateTimeStrict());
        conditionData.setDateTo(toDTP.getDateTimeStrict());
        LogSetColumn timestampColumn = logSet.getTimeStampColumn();
        if(timestampColumn != null)
            conditionData.setTimeStampColumnName(timestampColumn.getName());

        conditionData.setLogSet(logSet);
        List<LogSetEntry> data =  LogSetService.getInstance().filterData(conditionData);
        data = excludedWordsInMessageColumn(data);
        dataViewPanel.replaceData(data);
    }


    private List<LogSetEntry> excludedWordsInMessageColumn(List<LogSetEntry> data){
        if(excludeWordsTextField == null || excludeWordsTextField.getText().isEmpty())
            return data;

        String excludeWords = excludeWordsTextField.getText();
        List<String> excludeWordsList = List.of(excludeWords.split(","));
        //columnList = columnList.stream().filter(
        //                ((Predicate<? super LogSetColumn>) LogSetColumn :: isMessageType).negate()).toList();
        data = data.stream().filter(
                (entry -> !containsWordsFromList(entry, excludeWordsList))).toList();
        return data;
    }

    private boolean containsWordsFromList(LogSetEntry entry, List<String> excludeWordsList){
        if(entry == null)
            return false;
        String messageValue = entry.getMessageValue();
        if(messageValue == null || messageValue.isEmpty())
            return false;
        List<String> result = excludeWordsList.stream().filter(word -> messageValue.toUpperCase().contains(word.trim().toUpperCase())).toList();
        return !result.isEmpty();
    }

    private void releaseAllCombos(){
        for(Component component : dataCombos){
            if(!(component instanceof JComboBoxForColumn)){
                continue;
            }
            JComboBoxForColumn comboBoxForColumn = ((JComboBoxForColumn)component);
            if(comboBoxForColumn.getItemCount() == 0)
                continue;
            comboBoxForColumn.setSelectedIndex(0);

        }
    }

    private void releaseMessagesTextField(){
        this.messageTextField.setText("");
        this.excludeWordsTextField.setText("");
    }

    private JPanel getPanelForColumn(LogSetColumn column){
        JPanelXBoxLayout panel = new JPanelXBoxLayout();
        panel.setBorder(BorderFactory.createEmptyBorder());
        panel.add(new JLabel(column.getName()));
        panel.add(Box.createHorizontalStrut(10));

        String[] comboData = getDataForCombobox(column);
        JComboBox comboBox =  new JComboBoxForColumn(comboData, column);
        UIUtils.setSize(comboBox, 30, 250);
        dataCombos.add(comboBox);
        panel.add(comboBox);

        return panel;
    }

    private String[] getDataForCombobox(LogSetColumn column){
        if(column.isTimeStampType()){
            return new String[]{};
        }
        Set<String> result = new LinkedHashSet<>();
        result.add("ALL");
        List<String> dataForCombo = new ArrayList<>();
        for(LogSetEntry entry : this.data){
            dataForCombo.add(entry.getDynamicValue(column.getName()).getValue());
        }
        dataForCombo.sort(new DataComparator());
        result.addAll(dataForCombo);

        return result.toArray(String[]::new);
    }

    //TODO replace on event notification system
    public void dataUpdated(LogSet logSet, List<LogSetEntry> data){
        this.logSet = logSet;
        this.data = data;
        constructPanel();
    }

    private class DataComparator implements Comparator<String>{

        @Override
        public int compare(String str1, String str2) {

            return str1.compareTo(str2);
        }
    }
}
