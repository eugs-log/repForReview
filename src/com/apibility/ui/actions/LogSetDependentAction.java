package com.apibility.ui.actions;

import com.apibility.event.EventEnum;
import com.apibility.event.EventManager;
import com.apibility.event.IEventListener;

import javax.swing.*;

public abstract class LogSetDependentAction extends LogAnalyzerAction {

    public LogSetDependentAction(String name) {
        super(name);
        setEnabled(false);
        EventManager.getInstance().registerListener(EventEnum.EVENT_SELECTED_LOGSET,
                new IEventListener() {
                    @Override
                    public void eventFired(EventEnum event) {
                        setEnabled(true);
                    }
                });

        EventManager.getInstance().registerListener(EventEnum.EVENT_DESELECTED_LOGSET,
                new IEventListener() {
                    @Override
                    public void eventFired(EventEnum event) {
                        setEnabled(false);
                    }
                });

    }

    public LogSetDependentAction(String name, Icon icon) {
        super(name, icon);
    }

    public LogSetDependentAction(String name, String iconName) {
        super(name, iconName);
    }
}
