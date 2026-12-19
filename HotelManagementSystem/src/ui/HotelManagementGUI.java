// Student ID: <YOUR_STUDENT_ID>
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Guest;
import service.HotelService;

public class HotelManagementGUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtGuestId;
    private JTextField txtName;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JTextField txtRoomNumber;
    private JComboBox<String> cmbRoomType;
    private JTextField txtNights;
    private JTextField txtPricePerNight;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JTable guestTable;
    private DefaultTableModel tableModel;
    private JLabel lblSummary;
    private HotelService hotelService;

    public HotelManagementGUI() {
        hotelService = new HotelService();

        setTitle("Hotel Management System");
        setSize(1200, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel heading = new JLabel("HOTEL MANAGEMENT SYSTEM", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 12));
        formPanel.setBorder(BorderFactory.createTitledBorder("Guest & Booking Information"));

        formPanel.add(new JLabel("Guest ID:"));
        txtGuestId = new JTextField();
        formPanel.add(txtGuestId);

        formPanel.add(new JLabel("Guest Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Room Number:"));
        txtRoomNumber = new JTextField();
        formPanel.add(txtRoomNumber);

        formPanel.add(new JLabel("Room Type:"));
        cmbRoomType = new JComboBox<>(new String[]{"Standard", "Deluxe", "Suite"});
        formPanel.add(cmbRoomType);

        formPanel.add(new JLabel("Number of Nights:"));
        txtNights = new JTextField();
        formPanel.add(txtNights);

        formPanel.add(new JLabel("Price Per Night (BDT):"));
        txtPricePerNight = new JTextField("2500.0");
        formPanel.add(txtPricePerNight);

        cmbRoomType.addActionListener(e -> applyDefaultRoomRate());

        String[] columns = {
            "Guest ID", "Name", "Email", "Phone",
            "Room No", "Room Type", "Nights", "Price/Night", "Total Bill"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        guestTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(guestTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Guest Bookings"));

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(10, 8));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        btnAdd = new JButton("Add Booking");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        lblSummary = new JLabel("Total Bookings: 0 | Total Revenue: 0.00 BDT", SwingConstants.RIGHT);
        lblSummary.setFont(new Font("Arial", Font.BOLD, 13));

        southPanel.add(buttonPanel, BorderLayout.CENTER);
        southPanel.add(lblSummary, BorderLayout.SOUTH);
        mainPanel.add(southPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnAdd.addActionListener(e -> addGuest());
        btnSearch.addActionListener(e -> searchGuest());
        btnUpdate.addActionListener(e -> updateGuest());
        btnDelete.addActionListener(e -> deleteGuest());
        btnClear.addActionListener(e -> clearFields());

        guestTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedGuest();
            }
        });

        loadSampleData();
        setVisible(true);
    }

    private void applyDefaultRoomRate() {
        String selected = (String) cmbRoomType.getSelectedItem();
        if ("Standard".equals(selected)) {
            txtPricePerNight.setText("2500.0");
        } else if ("Deluxe".equals(selected)) {
            txtPricePerNight.setText("4500.0");
        } else if ("Suite".equals(selected)) {
            txtPricePerNight.setText("8000.0");
        }
    }

    private void loadSampleData() {
        hotelService.addGuest(new Guest("G-101", "Arif Rahman", "arif@example.com", "01711000001", "101", "Standard", 2, 2500.0));
        hotelService.addGuest(new Guest("G-102", "Nusrat Jahan", "nusrat@example.com", "01811000002", "205", "Deluxe", 3, 4500.0));
        refreshTable();
    }

    private void addGuest() {
        if (!validateFields()) {
            return;
        }
        String guestId = txtGuestId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String roomNumber = txtRoomNumber.getText().trim();
        String roomType = (String) cmbRoomType.getSelectedItem();
        int nights = Integer.parseInt(txtNights.getText().trim());
        double pricePerNight = Double.parseDouble(txtPricePerNight.getText().trim());

        if (hotelService.searchGuest(guestId) != null) {
            JOptionPane.showMessageDialog(this, "Guest ID already exists!");
            return;
        }
        if (hotelService.isRoomOccupied(roomNumber, null)) {
            JOptionPane.showMessageDialog(this, "Room " + roomNumber + " is already occupied!");
            return;
        }

        Guest guest = new Guest(guestId, name, email, phone, roomNumber, roomType, nights, pricePerNight);
        if (hotelService.addGuest(guest)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Booking added successfully!");
            clearFields();
        }
    }

    private void searchGuest() {
        String guestId = txtGuestId.getText().trim();
        if (guestId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Guest ID.");
            return;
        }
        Guest guest = hotelService.searchGuest(guestId);
        if (guest != null) {
            txtName.setText(guest.getName());
            txtEmail.setText(guest.getEmail());
            txtPhone.setText(guest.getPhone());
            txtRoomNumber.setText(guest.getRoomNumber());
            cmbRoomType.setSelectedItem(guest.getRoomType());
            txtNights.setText(String.valueOf(guest.getNights()));
            txtPricePerNight.setText(String.valueOf(guest.getPricePerNight()));
            JOptionPane.showMessageDialog(this, "Guest found successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Guest not found!");
        }
    }

    private void updateGuest() {
        if (!validateFields()) {
            return;
        }
        String guestId = txtGuestId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String roomNumber = txtRoomNumber.getText().trim();
        String roomType = (String) cmbRoomType.getSelectedItem();
        int nights = Integer.parseInt(txtNights.getText().trim());
        double pricePerNight = Double.parseDouble(txtPricePerNight.getText().trim());

        if (hotelService.searchGuest(guestId) == null) {
            JOptionPane.showMessageDialog(this, "Guest not found!");
            return;
        }
        if (hotelService.isRoomOccupied(roomNumber, guestId)) {
            JOptionPane.showMessageDialog(this, "Room " + roomNumber + " is already occupied by another guest!");
            return;
        }

        if (hotelService.updateGuest(guestId, name, email, phone, roomNumber, roomType, nights, pricePerNight)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Booking updated successfully!");
            clearFields();
        }
    }

    private void deleteGuest() {
        String guestId = txtGuestId.getText().trim();
        if (guestId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Guest ID.");
            return;
        }
        Guest guest = hotelService.searchGuest(guestId);
        if (guest == null) {
            JOptionPane.showMessageDialog(this, "Guest not found!");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this booking?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );
        if (choice == JOptionPane.YES_OPTION) {
            hotelService.deleteGuest(guestId);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Booking deleted successfully!");
            clearFields();
        }
    }

    private void clearFields() {
        txtGuestId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtRoomNumber.setText("");
        cmbRoomType.setSelectedIndex(0);
        txtNights.setText("");
        applyDefaultRoomRate();
        guestTable.clearSelection();
    }

    private boolean validateFields() {
        String guestId = txtGuestId.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String roomNumber = txtRoomNumber.getText().trim();
        String nightsText = txtNights.getText().trim();
        String priceText = txtPricePerNight.getText().trim();

        if (guestId.isEmpty() || name.isEmpty() || email.isEmpty() ||
            phone.isEmpty() || roomNumber.isEmpty() || nightsText.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return false;
        }

        try {
            int nights = Integer.parseInt(nightsText);
            if (nights <= 0) {
                JOptionPane.showMessageDialog(this, "Number of nights must be greater than 0.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid integer for Number of Nights.");
            return false;
        }

        try {
            double price = Double.parseDouble(priceText);
            if (price <= 0.0) {
                JOptionPane.showMessageDialog(this, "Price per night must be greater than 0.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Price Per Night.");
            return false;
        }

        return true;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Guest g : hotelService.getAllGuests()) {
            Object[] row = {
                g.getGuestId(),
                g.getName(),
                g.getEmail(),
                g.getPhone(),
                g.getRoomNumber(),
                g.getRoomType(),
                g.getNights(),
                String.format("%.2f", g.getPricePerNight()),
                String.format("%.2f", g.getTotalBill())
            };
            tableModel.addRow(row);
        }
        lblSummary.setText(String.format(
            "Total Bookings: %d | Total Revenue: %.2f BDT",
            hotelService.getAllGuests().size(),
            hotelService.getTotalRevenue()
        ));
    }

    private void loadSelectedGuest() {
        int selectedRow = guestTable.getSelectedRow();
        if (selectedRow >= 0) {
            txtGuestId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtName.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtEmail.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtPhone.setText(tableModel.getValueAt(selectedRow, 3).toString());
            txtRoomNumber.setText(tableModel.getValueAt(selectedRow, 4).toString());
            cmbRoomType.setSelectedItem(tableModel.getValueAt(selectedRow, 5).toString());
            txtNights.setText(tableModel.getValueAt(selectedRow, 6).toString());
            txtPricePerNight.setText(tableModel.getValueAt(selectedRow, 7).toString());
        }
    }
}
