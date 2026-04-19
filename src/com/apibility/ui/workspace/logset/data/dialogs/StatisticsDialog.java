package com.apibility.ui.workspace.logset.data.dialogs;

import com.apibility.Main;
import com.apibility.ui.utils.components.JButtonWithActionListener;
import com.apibility.ui.utils.components.JDialogWithEsc;
import com.apibility.ui.utils.layout.JPanelXBoxLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;

public class StatisticsDialog extends JDialogWithEsc {



    public StatisticsDialog(HashMap<String, String> statistics) {
        super(Main.getMainFrame(), "Statistics");
        setModal(true);
        constructDialog(statistics);
    }

    private void constructDialog(HashMap<String, String> statistics) {
        setSize(300,400);
        setLayout(new BorderLayout());
        add(getDataPane(statistics), BorderLayout.CENTER);
        add(getButtonPanel(), BorderLayout.SOUTH);
    }

    private JEditorPane getDataPane(HashMap<String, String> statistics){
        JEditorPane pane =  new JEditorPane();
        pane.setContentType("text/html");
        String text = "<html><body>";
        for(String key : statistics.keySet()){
            text += key + ": "+statistics.get(key)+"<br>";
        }
        text += "</body></html>";
        pane.setText(text);
        pane.setEditable(false);
        return pane;
    }

    private JPanel getButtonPanel(){
        JPanel panel =  new JPanelXBoxLayout();
        JButton okButton = new JButtonWithActionListener("OK"){
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        };
        panel.add(okButton);
        return panel;
    }
}
