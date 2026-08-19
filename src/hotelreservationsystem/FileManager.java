package hotelreservationsystem;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String FILE_NAME = "reservations.txt";

    public static void saveReservation(Reservation reservation) {

        try (FileWriter fileWriter = new FileWriter(FILE_NAME, true);
             PrintWriter writer = new PrintWriter(fileWriter)) {

            writer.println(reservationToLine(reservation));

        } catch (IOException e) {
            System.out.println("Error saving reservation: "
                    + e.getMessage());
        }
    }

    public static List<Reservation> loadReservations(List<Room> rooms) {

        List<Reservation> reservations = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return reservations;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {

                    String[] data = line.split(",", -1);

                    if (data.length < 11) {
                        continue;
                    }

                    String reservationId = data[0];
                    String name = data[1];
                    String phone = data[2];
                    String email = data[3];

                    int roomNumber =
                            Integer.parseInt(data[4]);

                    String roomType = data[5];
                    String checkIn = data[6];
                    String checkOut = data[7];

                    int numberOfGuests =
                            Integer.parseInt(data[8]);

                    double totalAmount =
                            Double.parseDouble(data[9]);

                    String paymentStatus = data[10];

                    Room room = findRoom(
                            rooms,
                            roomNumber
                    );

                    if (room == null) {
                        continue;
                    }

                    Guest guest = new Guest(
                            name,
                            phone,
                            email
                    );

                    Reservation reservation =
                            new Reservation(
                                    reservationId,
                                    guest,
                                    room,
                                    checkIn,
                                    checkOut,
                                    numberOfGuests,
                                    totalAmount
                            );

                    reservation.setPaymentStatus(
                            paymentStatus
                    );

                    reservations.add(reservation);

                    room.setAvailable(false);

                } catch (Exception e) {

                    System.out.println(
                            "Skipping invalid reservation record."
                    );
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Error loading reservations: "
                    + e.getMessage()
            );
        }

        return reservations;
    }

    public static void rewriteReservations(
            List<Reservation> reservations) {

        try (FileWriter fileWriter =
                     new FileWriter(FILE_NAME, false);
             PrintWriter writer =
                     new PrintWriter(fileWriter)) {

            for (Reservation reservation : reservations) {
                writer.println(
                        reservationToLine(reservation)
                );
            }

        } catch (IOException e) {

            System.out.println(
                    "Error updating reservations file: "
                    + e.getMessage()
            );
        }
    }

    private static String reservationToLine(
            Reservation reservation) {

        return reservation.getReservationId() + "," +
                clean(reservation.getGuest().getName()) + "," +
                clean(reservation.getGuest().getPhone()) + "," +
                clean(reservation.getGuest().getEmail()) + "," +
                reservation.getRoom().getRoomNumber() + "," +
                reservation.getRoom().getRoomType() + "," +
                reservation.getCheckIn() + "," +
                reservation.getCheckOut() + "," +
                reservation.getNumberOfGuests() + "," +
                reservation.getTotalAmount() + "," +
                reservation.getPaymentStatus();
    }

    private static String clean(String value) {

        if (value == null) {
            return "";
        }

        return value.replace(",", " ");
    }

    private static Room findRoom(
            List<Room> rooms,
            int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }
}