import javax.swing.*;
import java.awt.*;

public class CodeAlpha_HotelReservationSystem
        extends JFrame {

    private JTextArea displayArea;

    private CodeAlpha_HotelManager manager;

    public CodeAlpha_HotelReservationSystem() {

        manager = new CodeAlpha_HotelManager();

        setTitle(
                "CodeAlpha Hotel Reservation System");

        setSize(800, 500);

        setDefaultCloseOperation(
                EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel panel =
                new JPanel();

        JButton viewRooms =
                new JButton("View Rooms");

        JButton bookRoom =
                new JButton("Book Room");

        JButton cancelRoom =
                new JButton("Cancel Booking");

        JButton viewBookings =
                new JButton("View Bookings");

        JButton saveBookings =
                new JButton("Save");

        panel.add(viewRooms);
        panel.add(bookRoom);
        panel.add(cancelRoom);
        panel.add(viewBookings);
        panel.add(saveBookings);

        add(panel,
                BorderLayout.NORTH);

        displayArea =
                new JTextArea();

        displayArea.setEditable(false);

        add(new JScrollPane(displayArea),
                BorderLayout.CENTER);

        viewRooms.addActionListener(
                e -> showRooms());

        bookRoom.addActionListener(
                e -> bookRoom());

        cancelRoom.addActionListener(
                e -> cancelRoom());

        viewBookings.addActionListener(
                e -> showBookings());

        saveBookings.addActionListener(
                e -> saveBookings());

        setVisible(true);
    }

    private void showRooms() {

        displayArea.setText("");

        for (CodeAlpha_Room room :
                manager.getRooms()) {

            displayArea.append(
                    room.toString()
                            + "\n");
        }
    }

    private void bookRoom() {

        String name =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Customer Name");

        String roomInput =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Room Number");

        int roomNumber =
                Integer.parseInt(roomInput);

        if (manager.bookRoom(
                name,
                roomNumber)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Payment Successful!\nBooking Confirmed.");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Room Not Available.");
        }
    }

    private void cancelRoom() {

        String roomInput =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Room Number");

        int roomNumber =
                Integer.parseInt(roomInput);

        if (manager.cancelReservation(
                roomNumber)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Reservation Cancelled.");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Reservation Not Found.");
        }
    }

    private void showBookings() {

        displayArea.setText("");

        for (CodeAlpha_Reservation r :
                manager.getReservations()) {

            displayArea.append(
                    r.toString()
                            + "\n");
        }
    }

    private void saveBookings() {

        CodeAlpha_FileManager
                .saveReservations(
                        manager.getReservations());

        JOptionPane.showMessageDialog(
                this,
                "Bookings Saved Successfully!");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                CodeAlpha_HotelReservationSystem::new);
    }
}