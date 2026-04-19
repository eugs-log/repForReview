package com.apibility.ui.utils;


import com.apibility.Main;
import com.apibility.processes.IProcessProgressListener;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;



/**
 * Created by IntelliJ IDEA.
 * User: Owner
 * Date: 11.05.2006
 * Time: 10:13:11
 * To change this template use File | Settings | File Templates.
 */
public class UIUtils {

    public static void setSize(Component component, Dimension size) {
        component.setPreferredSize(size);
        component.setMinimumSize(size);
        component.setMaximumSize(size);
        component.setSize(size);
    }

    public static void setPreferredHeight(JComponent component, int height){
        Dimension dimension = component.getPreferredSize();
        dimension.height = height;
        setSize(component, dimension);
    }

    public static void setSize(Component component, int height, int width) {
        setSize(component, new Dimension(width, height));
    }

    public static Dimension getSize(int height, int width) {
        return new Dimension(width, height);
    }


    public static ImageIcon getImageIcon(String imagePath) {
        try {
            InputStream is = UIUtils.class.getResourceAsStream(imagePath);
            if(is == null)
                return new ImageIcon();
            BufferedImage bImage = ImageIO.read(is);
            ImageIcon ii =  new ImageIcon(bImage);

            return ii;
        } catch (IOException e) {

        }
        return new ImageIcon(imagePath);
    }

    public static ImageIcon getStandardIcon(String iconName){
        return getImage("/com/apibility/icons/"+iconName);
    }


    public static ImageIcon getImage(String imagePath) {
        try {
            InputStream is = UIUtils.class.getResourceAsStream(imagePath);
            if(is == null)
                return new ImageIcon();
            BufferedImage bImage = ImageIO.read(is);
            return new ImageIcon(bImage);
        } catch (IOException e) {

        }
        return new ImageIcon(imagePath);
    }

    public static void displayErrorDialog(String title, String message){
        JOptionPane.showMessageDialog( Main.getMainFrame(),
                message,title, JOptionPane.ERROR_MESSAGE);
    }

    public static int displayConfirmDialog(String message){
        return JOptionPane.showConfirmDialog(Main.getMainFrame(), message, "", JOptionPane.OK_CANCEL_OPTION);
    }

    public static void displayInfoDialog(String message, String title){
        JOptionPane.showMessageDialog( Main.getMainFrame(),
                message, title , JOptionPane.INFORMATION_MESSAGE);

    }

    public static void displayErrorDialog(String message){
        JOptionPane.showMessageDialog( Main.getMainFrame(),
                message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void updateProgress(IProcessProgressListener listener, String label, long current, long overall){
        if(listener == null){
            return;
        }
        int percentage = (int) (((float)current/overall) * 100);
        listener.percentageCompleted(label, percentage);
    }



    public static void displayDialog(final JDialog dialog) {
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {
                dialog.setVisible(true);
            }
        });
    }


    public static void disposeDialog(final JDialog dialog) {
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {
                dialog.setVisible(false);
            }
        });
    }

}
