import java.util.ArrayList;

public class CodeAlpha_HotelManager {

    private ArrayList<CodeAlpha_Room> rooms;
    private ArrayList<CodeAlpha_Reservation> reservations;

    public CodeAlpha_HotelManager() {

        rooms = new ArrayList<>();
        reservations = new ArrayList<>();

        rooms.add(new CodeAlpha_Room(101,
                "Standard", 2000));

        rooms.add(new CodeAlpha_Room(102,
                "Standard", 2000));

        rooms.add(new CodeAlpha_Room(201,
                "Deluxe", 3500));

        rooms.add(new CodeAlpha_Room(202,
                "Deluxe", 3500));

        rooms.add(new CodeAlpha_Room(301,
                "Suite", 6000));
    }

    public ArrayList<CodeAlpha_Room> getRooms() {
        return rooms;
    }

    public ArrayList<CodeAlpha_Reservation> getReservations() {
        return reservations;
    }

    public boolean bookRoom(String customerName,
                            int roomNumber) {

        for (CodeAlpha_Room room : rooms) {

            if (room.getRoomNumber() == roomNumber
                    && room.isAvailable()) {

                room.setAvailable(false);

                reservations.add(
                        new CodeAlpha_Reservation(
                                customerName,
                                roomNumber,
                                room.getCategory(),
                                room.getPrice()));

                return true;
            }
        }

        return false;
    }

    public boolean cancelReservation(
            int roomNumber) {

        for (CodeAlpha_Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {

                room.setAvailable(true);

                reservations.removeIf(
                        r -> r.getRoomNumber()
                                == roomNumber);

                return true;
            }
        }

        return false;
    }
}