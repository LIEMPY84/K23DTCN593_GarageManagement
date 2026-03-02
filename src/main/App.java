package main;

/**
 *
 * @author PC
 */

import view.MainFrame;

public class App {
    public static void main(String[] args) {
        // Code chuẩn để chạy giao diện Swing
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }
}
