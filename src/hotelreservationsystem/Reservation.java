package hotelreservationsystem;

public class Reservation {

    private String reservationId;
    private Guest guest;
    private Room room;
    private String checkIn;
    private String checkOut;
    private int numberOfGuests;
    private double totalAmount;
    private String paymentStatus;

    public Reservation(String reservationId, Guest guest, Room room,
            String checkIn, String checkOut, int numberOfGuests,
            double totalAmount) {

        this.reservationId = reservationId;
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.numberOfGuests = numberOfGuests;
        this.totalAmount = totalAmount;
        this.paymentStatus = "Pending";
    }

    public String getReservationId() {
        return reservationId;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}