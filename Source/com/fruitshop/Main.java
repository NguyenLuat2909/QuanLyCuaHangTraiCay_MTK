package com.fruitshop;

import com.fruitshop.views.MainFrame;
import com.fruitshop.database.DatabaseManager;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Main class - Entry point của ứng dụng
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Set Look and Feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Khởi tạo database
        DatabaseManager.getInstance();

        // Chạy GUI trên Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
