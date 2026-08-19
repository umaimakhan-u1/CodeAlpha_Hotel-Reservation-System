package hotelreservationsystem;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private List<Room> rooms;
    private List<Reservation> reservations;

    public Hotel() {

        rooms = new ArrayList<>();
        reservations = new ArrayList<>();

        initializeRooms();

        loadSavedReservations();
    }

    private void initializeRooms() {

        rooms.add(new Room(101, "Standard", 5000));
        rooms.add(new Room(102, "Standard", 5000));
        rooms.add(new Room(103, "Standard", 5000));

        rooms.add(new Room(201, "Deluxe", 8000));
        rooms.add(new Room(202, "Deluxe", 8000));
        rooms.add(new Room(203, "Deluxe", 8000));

        rooms.add(new Room(301, "Suite", 12000));
        rooms.add(new Room(302, "Suite", 12000));
    }

    private void loadSavedReservations() {

        reservations =
                FileManager.loadReservations(rooms);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public List<Room> searchAvailableRooms(
            String roomType) {

        List<Room> availableRooms =
                new ArrayList<>();

        for (Room room : rooms) {

            if (room.isAvailable()
                    && room.getRoomType()
                    .equalsIgnoreCase(roomType)) {

                availableRooms.add(room);
            }
        }

        return availableRooms;
    }

    public boolean bookRoom(Room room) {

        if (room != null && room.isAvailable()) {

            room.setAvailable(false);

            return true;
        }

        return false;
    }

    public void addReservation(
            Reservation reservation) {

        reservations.add(reservation);
    }

    public boolean cancelReservation(
            String reservationId) {

        Reservation reservation =
                findReservation(reservationId);

        if (reservation == null) {
            return false;
        }

        reservation.getRoom()
                .setAvailable(true);

        reservations.remove(reservation);

        FileManager.rewriteReservations(
                reservations
        );

        return true;
    }

    public Reservation findReservation(
            String reservationId) {

        for (Reservation reservation :
                reservations) {

            if (reservation.getReservationId()
                    .equalsIgnoreCase(reservationId)) {

                return reservation;
            }
        }

        return null;
    }

    public String generateReservationId() {

        int maxNumber = 0;

        for (Reservation reservation :
                reservations) {

            String id =
                    reservation.getReservationId();

            if (id != null
                    && id.startsWith("RES-")) {

                try {

                    int number =
                            Integer.parseInt(
                                    id.substring(4)
                            );

                    if (number > maxNumber) {
                        maxNumber = number;
                    }

                } catch (NumberFormatException ignored) {
                }
            }
        }

        return "RES-" +
                String.format(
                        "%04d",
                        maxNumber + 1
                );
    }

    public void updateReservationFile() {

        FileManager.rewriteReservations(
                reservations
        );
    }
}