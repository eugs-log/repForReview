package com.apibility.ui.utils.components;

import com.apibility.dto.LogSetColumn;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class JTextFieldWithEnterListener extends JTextField {

    public JTextFieldWithEnterListener() {
        addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_ENTER){
                    enterPressed();
                }

            }

            @Override
            public void keyReleased(KeyEvent e) {

            }
        });
    }

    public void enterPressed(){

    }



}
