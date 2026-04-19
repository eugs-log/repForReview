package com.apibility.ui.wizard;

import com.apibility.Main;
import com.apibility.ui.utils.components.JDialogWithEsc;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class WizardDialog extends JDialogWithEsc {

    private IWizardPanel wizardPanel = null;
    private JPanel buttonsPanel = new JPanel();
    private JPanel bottomPanel = new JPanel();
    private LinkedList<IWizardPanel> screens = new LinkedList<>();
    private JPanel errorPanel = new JPanel();

    public WizardDialog(String title) {
        super(Main.getMainFrame(), title);
        setLayout(new BorderLayout());

        add(bottomPanel, BorderLayout.SOUTH);

        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.add(errorPanel);
        bottomPanel.add(buttonsPanel);
        bottomPanel.add(Box.createVerticalStrut(20));
       // UIUtils.setSize(errorPanel, 10, 200);

        setModal(true);
    }

    private void goNext() {
        if(wizardPanel == null)
            return;
        try {
            wizardPanel.storeState();
            wizardPanel.validateInput();

        } catch (WizardValidationException e) {
            displayError(e);
            return;
        }
        cleanErrors();

        remove(wizardPanel.getPanel());
        wizardPanel = getNextPanel();
        if(wizardPanel == null)
            return;
        add(wizardPanel.getPanel());

        drawButtons();
        updateWizardUI();
    }

    private void cleanErrors() {
         errorPanel.removeAll();
    }

    private void displayError(WizardValidationException e){
        errorPanel.removeAll();
        JLabel label = new JLabel(e.getMessage());
        label.setForeground(Color.RED);
        errorPanel.add(label);
        repaint();
        revalidate();
    }

    private IWizardPanel getNextPanel(){
        int currentIndexOf = screens.indexOf(wizardPanel);
        if(currentIndexOf == -1)
            return null;
        return screens.get(currentIndexOf+1);
    }

    private IWizardPanel getPreviousPanel(){
        int currentIndexOf = screens.indexOf(wizardPanel);
        if(currentIndexOf == -1)
            return null;
        return screens.get(currentIndexOf-1);
    }

    private void goPrevious(){
        if(wizardPanel == null)
            return;
        wizardPanel.storeState();
        cleanErrors();

        remove(wizardPanel.getPanel());
        wizardPanel =  getPreviousPanel();
        if(wizardPanel == null)
            return;
        add(wizardPanel.getPanel());

        drawButtons();
        updateWizardUI();
    }

    private void drawButtons(){
        if(wizardPanel == null)
            return;
        buttonsPanel.removeAll();
        buttonsPanel.add(Box.createHorizontalGlue());
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.X_AXIS));

        if(screens.size() > 1 && screens.getFirst().equals(wizardPanel)) {
            JButton cancelButton = new JButton("Cancel");
            cancelButton.addActionListener(e -> {
                dispose();
            });
            buttonsPanel.add(cancelButton);
        }
        else if(screens.size() > 1){
            JButton backButton = new JButton("Back");
            backButton.addActionListener(e -> {
                goPrevious();
            });
            buttonsPanel.add(backButton);
        }
        buttonsPanel.add(Box.createHorizontalStrut(10));

        if(screens.size() == 1){
            JButton finishButton = new JButton("Close");
            finishButton.addActionListener(e -> dispose());
            buttonsPanel.add(finishButton);
        }
        else if(!screens.getLast().equals(wizardPanel)){
            JButton nextButton = new JButton("Next>");
            nextButton.addActionListener(e -> goNext());
            buttonsPanel.add(nextButton);
        }
        else{
            JButton finishButton = new JButton("Finish");
            finishButton.addActionListener(e -> finishWizard());
            buttonsPanel.add(finishButton);
        }
        buttonsPanel.add(Box.createHorizontalStrut(30));
    }

    private void updateWizardUI(){
        wizardPanel.restoreState();
        repaint();
        revalidate();
    }

    public void setScreens(LinkedList<IWizardPanel> screens){
        this.screens = screens;
    }

    private void finishWizard(){
           dispose();
    }

    public void construct() {
        if(this.screens == null){
            return;
        }
        wizardPanel = screens.getFirst();
        add(wizardPanel.getPanel(), BorderLayout.CENTER);
        drawButtons();
        updateWizardUI();
    }
}
