
package com.oibsip.reservation;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CancellationFrame extends JFrame {

    private JTextField pnrField;
    private JTextArea detailsArea;
    private JButton fetchButton;
    private JButton cancelButton;

    private long currentPNR;

    public CancellationFrame() {

        setTitle("Ticket Cancellation");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        pnrField = new JTextField();
        fetchButton = new JButton("Fetch Details");
        cancelButton = new JButton("Cancel Reservation");

        topPanel.add(new JLabel("Enter PNR Number:"));
        topPanel.add(pnrField);
        topPanel.add(new JLabel(""));
        topPanel.add(fetchButton);

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(detailsArea), BorderLayout.CENTER);
        panel.add(cancelButton, BorderLayout.SOUTH);

        add(panel);

        cancelButton.setEnabled(false);

        fetchButton.addActionListener(e -> fetchReservation());

        cancelButton.addActionListener(e -> cancelReservation());
    }

    private void fetchReservation() {

        try {

            currentPNR = Long.parseLong(pnrField.getText().trim());

            String sql = "SELECT * FROM reservations WHERE pnr = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setLong(1, currentPNR);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        detailsArea.setText(
                                "PNR: " + rs.getLong("pnr") + "\n" +
                                "Passenger: " + rs.getString("passenger_name") + "\n" +
                                "Train Number: " + rs.getString("train_number") + "\n" +
                                "Train Name: " + rs.getString("train_name") + "\n" +
                                "Class: " + rs.getString("travel_class") + "\n" +
                                "Journey Date: " + rs.getDate("journey_date") + "\n" +
                                "Source: " + rs.getString("source") + "\n" +
                                "Destination: " + rs.getString("destination")
                        );

                        cancelButton.setEnabled(true);

                    } else {

                        detailsArea.setText("Reservation not found!");
                        cancelButton.setEnabled(false);
                    }
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid PNR number!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    private void cancelReservation() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this reservation?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            String sql = "DELETE FROM reservations WHERE pnr = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setLong(1, currentPNR);

                int result = ps.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(this,
                            "Reservation Cancelled Successfully!");

                    detailsArea.setText("");
                    pnrField.setText("");
                    cancelButton.setEnabled(false);

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Reservation not found!");
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }
}
