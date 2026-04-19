//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.jdesktop.swingx;

import java.awt.*;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicOptionPaneUI.ButtonAreaLayout;
import org.jdesktop.swingx.action.BoundAction;
import org.jdesktop.swingx.plaf.LookAndFeelAddons;

public class JXDialog extends JDialog {
    public static final String EXECUTE_ACTION_COMMAND = "execute";
    public static final String CLOSE_ACTION_COMMAND = "close";
    public static final String UIPREFIX = "XDialog.";
    JComponent content;

    public JXDialog(Dialog owner, JComponent content) {
        super(owner);
        this.setContent(content);
    }

    public JXDialog(Frame frame, JComponent content) {
        super(frame);
        this.setContent(content);
    }

    private void setContent(JComponent content) {
        if (this.content != null) {
            throw new IllegalStateException("content must not be set more than once");
        } else {
            this.initActions();
            Action contentCloseAction = content.getActionMap().get("close");
            if (contentCloseAction != null) {
                this.putAction("close", contentCloseAction);
            }

            Action contentExecuteAction = content.getActionMap().get("execute");
            if (contentExecuteAction != null) {
                this.putAction("execute", contentExecuteAction);
            }

            this.content = content;
            this.build();
            this.setTitle(content.getName());
        }
    }

    private void build() {
        JComponent contentBox = new Box(3);
        contentBox.add(this.content);
        JComponent buttonPanel = this.createButtonPanel();
        contentBox.add(buttonPanel);
        contentBox.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        this.add(contentBox);
    }

    public void setVisible(boolean visible) {
        if (this.content == null) {
            throw new IllegalStateException("content must be built before showing the dialog");
        } else {
            super.setVisible(visible);
        }
    }

    public void doClose() {
        this.dispose();
    }

    private void initActions() {
        Action defaultAction = this.createCloseAction();
        this.putAction("close", defaultAction);
        this.putAction("execute", defaultAction);
    }

    private Action createCloseAction() {
        String actionName = this.getUIString("close");
        BoundAction action = new BoundAction(actionName, "close");
        action.registerCallback(this, "doClose");
        return action;
    }

    protected JComponent createButtonPanel() {
        JPanel panel = new JPanel(new ButtonAreaLayout(true, 6)) {
            public Dimension getMaximumSize() {
                return this.getPreferredSize();
            }
        };
        panel.setBorder(BorderFactory.createEmptyBorder(9, 0, 0, 0));
        Action findAction = this.getAction("execute");
        Action closeAction = this.getAction("close");
        JButton findButton;
        panel.add(findButton = new JButton(findAction));
        panel.add(new JButton(closeAction));
        KeyStroke enterKey = KeyStroke.getKeyStroke(10, 0, false);
        KeyStroke escapeKey = KeyStroke.getKeyStroke(27, 0, false);
        InputMap inputMap = this.getRootPane().getInputMap(1);
        inputMap.put(enterKey, "execute");
        inputMap.put(escapeKey, "close");
        this.getRootPane().setDefaultButton(findButton);
        return panel;
    }

    private void putAction(Object key, Action action) {
        this.getRootPane().getActionMap().put(key, action);
    }

    private Action getAction(Object key) {
        return this.getRootPane().getActionMap().get(key);
    }

    private String getUIString(String key) {
        String text = UIManager.getString("XDialog." + key);
        return text != null ? text : key;
    }

    static {
        LookAndFeelAddons.getAddon();
    }
}
