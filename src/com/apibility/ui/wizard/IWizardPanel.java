package com.apibility.ui.wizard;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public interface IWizardPanel {
    JPanel getPanel();
    default void storeState(){}
    default void restoreState(){}

    //may be incorrect values return via return parameter from function, not from exception itself
    default void validateInput() throws WizardValidationException {}

    default Map<String, Object> getValues(){
        return new HashMap<>();
    }

}
