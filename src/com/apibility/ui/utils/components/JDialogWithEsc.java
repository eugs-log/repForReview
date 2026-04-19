package com.apibility.ui.utils.components;

import com.apibility.Main;
import com.apibility.ui.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class JDialogWithEsc extends JDialog {

    public JDialogWithEsc() {
        super();
        addEscapeListener();
    }

    public JDialogWithEsc(Frame owner) {
        super(owner);
        addEscapeListener();
    }

    public JDialogWithEsc(Frame owner, boolean modal) {
        super(owner, modal);
        addEscapeListener();
    }

    public JDialogWithEsc(Frame owner, String title) {
        super(owner, title);
        addEscapeListener();
    }

    public JDialogWithEsc(Frame owner, String title, boolean modal) {
        super(owner, title, modal);
        addEscapeListener();
    }

    public JDialogWithEsc(Frame owner, String title, boolean modal, GraphicsConfiguration gc) {
        super(owner, title, modal, gc);
        addEscapeListener();
    }

    public JDialogWithEsc(Dialog owner) {
        super(owner);
        addEscapeListener();
    }

    public JDialogWithEsc(Dialog owner, boolean modal) {
        super(owner, modal);
        addEscapeListener();
    }

    public JDialogWithEsc(Dialog owner, String title) {
        super(owner, title);
        addEscapeListener();
    }

    public JDialogWithEsc(Dialog owner, String title, boolean modal) {
        super(owner, title, modal);
        addEscapeListener();
    }

    public JDialogWithEsc(Window owner) {
        super(owner);
        addEscapeListener();
    }

    public JDialogWithEsc(Window owner, ModalityType modalityType) {
        super(owner, modalityType);
        addEscapeListener();
    }

    public JDialogWithEsc(Window owner, String title) {
        super(owner, title);
        addEscapeListener();
    }

    public JDialogWithEsc(Window owner, String title, ModalityType modalityType) {
        super(owner, title, modalityType);
        addEscapeListener();
    }

    public JDialogWithEsc(Window owner, String title, ModalityType modalityType, GraphicsConfiguration gc) {
        super(owner, title, modalityType, gc);
        addEscapeListener();
    }


    private void addEscapeListener(){
        this.setModal(true);
        this.pack();
        this.setLocationRelativeTo(Main.getMainFrame());

        ActionListener escListener = new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        };

        getRootPane().registerKeyboardAction(escListener,
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
    }
}
