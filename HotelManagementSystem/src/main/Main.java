// Student ID: <YOUR_STUDENT_ID>
package main;

import javax.swing.SwingUtilities;
import ui.HotelManagementGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HotelManagementGUI();
        });
    }
}
