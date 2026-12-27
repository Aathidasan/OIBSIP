
package com.oibsip.reservation;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.sql.ResultSet;

public class ReservationFrame extends JFrame {

    private JTextField passengerField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JTextField dateField;
    private JTextField sourceField;
    private JTextField destinationField;

    private JComboBox<String> classBox;

    public ReservationFrame() {

        setTitle("Online Railway Reservation");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 30, 20, 30));

        passengerField = new JTextField();
        trainNumberField = new JTextField();
        trainNameField = new JTextField();

        trainNameField.setEditable(false);

        // Fetch train name when Enter is pressed
        trainNumberField.addActionListener(e -> fetchTrainName());

        dateField = new JTextField();
        sourceField = new JTextField();
        destinationField = new JTextField();

        classBox = new JComboBox<>(new String[]{
                "Sleeper", "AC 3 Tier", "AC 2 Tier", "First Class"
        });

        JButton bookButton = new JButton("Book Ticket");
        JButton cancelTicketButton = new JButton("Cancel Ticket");

        panel.add(new JLabel("Passenger Name:"));
        panel.add(passengerField);

        panel.add(new JLabel("Train Number:"));
        panel.add(trainNumberField);

        panel.add(new JLabel("Train Name:"));
        panel.add(trainNameField);

        panel.add(new JLabel("Journey Class:"));
        panel.add(classBox);

        panel.add(new JLabel("Journey Date (YYYY-MM-DD):"));
        panel.add(dateField);

        panel.add(new JLabel("Source:"));
        panel.add(sourceField);

        panel.add(new JLabel("Destination:"));
        panel.add(destinationField);

        panel.add(bookButton);
        panel.add(cancelTicketButton);

        add(panel);

        // Booking button action
        bookButton.addActionListener(e -> bookTicket());

        // Cancellation button action
        cancelTicketButton.addActionListener(e -> {
            new CancellationFrame().setVisible(true);
        });
    }

    // Fetch train name from MySQL
    private void fetchTrainName() {

        String trainNumber = trainNumberField.getText().trim();

        if (trainNumber.isEmpty()) {
            return;
        }

        String sql = "SELECT train_name FROM trains WHERE train_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, trainNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    trainNameField.setText(
                            rs.getString("train_name"));

                } else {

                    trainNameField.setText("");

                    JOptionPane.showMessageDialog(this,
                            "Train number not found!");
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Database Error: " + e.getMessage());
        }
    }

    // Book railway ticket
    private void bookTicket() {

        String passenger = passengerField.getText().trim();
        String trainNumber = trainNumberField.getText().trim();
        String trainName = trainNameField.getText().trim();
        String travelClass = (String) classBox.getSelectedItem();
        String journeyDate = dateField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();

        if (!trainNumber.matches("\\d+")) {

            JOptionPane.showMessageDialog(this,
                    "Train number must contain digits only!");

            return;
        }

        if (source.equalsIgnoreCase(destination)) {

            JOptionPane.showMessageDialog(this,
                    "Source and destination cannot be the same!");

            return;
        }

        try {

        	LocalDate parsedDate = LocalDate.parse(journeyDate);

        	if (parsedDate.isBefore(LocalDate.now())) {

        	    JOptionPane.showMessageDialog(this,
        	            "Journey date cannot be in the past!");

        	    return;
        	}

        	Date date = Date.valueOf(parsedDate);

            long pnr = System.currentTimeMillis();

            String sql = "INSERT INTO reservations "
                    + "(pnr, passenger_name, train_number, train_name, "
                    + "travel_class, journey_date, source, destination) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setLong(1, pnr);
                ps.setString(2, passenger);
                ps.setString(3, trainNumber);
                ps.setString(4, trainName);
                ps.setString(5, travelClass);
                ps.setDate(6, date);
                ps.setString(7, source);
                ps.setString(8, destination);


                ps.executeUpdate();

                String confirmation =
        "TICKET BOOKED SUCCESSFULLY!\n\n"
        + "PNR Number: " + pnr + "\n"
        + "Passenger: " + passenger + "\n"
        + "Train Number: " + trainNumber + "\n"
        + "Train Name: " + trainName + "\n"
        + "Journey Class: " + travelClass + "\n"
        + "Journey Date: " + date + "\n"
        + "Source: " + source + "\n"
        + "Destination: " + destination;

JOptionPane.showMessageDialog(
        this,
        confirmation,
        "Booking Confirmation",
        JOptionPane.INFORMATION_MESSAGE
);

            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid date! Use YYYY-MM-DD format.");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Database Error: " + e.getMessage());
        }
        
        
        

if (!passenger.matches("^[\\p{L}][\\p{L} .'-]*$")) {

    JOptionPane.showMessageDialog(this,
            "Please enter a valid passenger name!");

    return;
}

if (!trainNumber.matches("\\d+")) {

    JOptionPane.showMessageDialog(this,
            "Train number must contain digits only!");

    return;
}

if (!isValidTrainNumber(trainNumber)) {

    JOptionPane.showMessageDialog(this,
            "Invalid Train Number!");

    return;
}


    }

private boolean isValidTrainNumber(String trainNumber) {

    String sql = "SELECT train_name FROM trains WHERE train_number = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, trainNumber);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                trainNameField.setText(rs.getString("train_name"));
                return true;
            }

            trainNameField.setText("");
            return false;
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Database Error: " + e.getMessage());

        return false;
    }
}
 
    


}
