package hotelreservationsystem;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class HotelGUI extends JFrame {

    private final Color NAVY = new Color(74, 25, 55);
    private final Color DARK_PINK = new Color(170, 45, 105);
    private final Color PINK = new Color(235, 95, 150);

    private final Color LIGHT_PINK = new Color(255, 228, 238);
    private final Color SOFT_PINK = new Color(255, 210, 225);
    private final Color CARD_PINK = new Color(255, 245, 249);

    private final Color GOLD = new Color(218, 165, 70);
    private final Color GREEN = new Color(46, 160, 95);
    private final Color RED = new Color(205, 55, 80);

    private final Color DARK_TEXT = new Color(74, 35, 55);
    private final Color GRAY = new Color(105, 75, 90);

    private Hotel hotel;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField checkInField;
    private JTextField checkOutField;
    private JTextField guestsField;

    private JComboBox<String> roomTypeCombo;

    private JTable roomTable;
    private DefaultTableModel roomModel;

    private JLabel totalRoomsLabel;
    private JLabel availableRoomsLabel;
    private JLabel bookedRoomsLabel;
    private JLabel reservationsLabel;

    public HotelGUI() {

        hotel = new Hotel();

        setTitle("Hotel Reservation System");

        setSize(1250, 750);

        setMinimumSize(
                new Dimension(1000, 650)
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        createInterface();

        updateStatistics();
    }

    private void createInterface() {

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(LIGHT_PINK);

        mainPanel.add(
                createSidebar(),
                BorderLayout.WEST
        );

        mainPanel.add(
                createContent(),
                BorderLayout.CENTER
        );

        add(mainPanel);
    }

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(
                new Dimension(235, 700)
        );

        sidebar.setBackground(NAVY);

        sidebar.setLayout(
                new BoxLayout(
                        sidebar,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel hotelIcon =
                new JLabel("♥");

        hotelIcon.setForeground(PINK);

        hotelIcon.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        42
                )
        );

        hotelIcon.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel logo =
                new JLabel("HOTEL");

        logo.setForeground(Color.WHITE);

        logo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        30
                )
        );

        logo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel subtitle =
                new JLabel(
                        "RESERVATION SYSTEM"
                );

        subtitle.setForeground(GOLD);

        subtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        sidebar.add(
                Box.createVerticalStrut(25)
        );

        sidebar.add(hotelIcon);

        sidebar.add(logo);

        sidebar.add(
                Box.createVerticalStrut(3)
        );

        sidebar.add(subtitle);

        sidebar.add(
                Box.createVerticalStrut(45)
        );

        JButton dashboardButton =
                createSidebarButton(
                        "⌂   Dashboard"
                );

        JButton roomsButton =
                createSidebarButton(
                        "▣   Rooms"
                );

        JButton reservationsButton =
                createSidebarButton(
                        "☰   Reservations"
                );

        JButton paymentButton =
                createSidebarButton(
                        "$   Payments"
                );

        JButton exitButton =
                createSidebarButton(
                        "×   Exit"
                );

        dashboardButton.addActionListener(
                e -> showDashboard()
        );

        roomsButton.addActionListener(
                e -> searchRooms()
        );

        reservationsButton.addActionListener(
                e -> showReservations()
        );

        paymentButton.addActionListener(
                e -> processPayment()
        );

        exitButton.addActionListener(
                e -> confirmExit()
        );

        sidebar.add(dashboardButton);

        sidebar.add(
                Box.createVerticalStrut(8)
        );

        sidebar.add(roomsButton);

        sidebar.add(
                Box.createVerticalStrut(8)
        );

        sidebar.add(reservationsButton);

        sidebar.add(
                Box.createVerticalStrut(8)
        );

        sidebar.add(paymentButton);

        sidebar.add(
                Box.createVerticalGlue()
        );

        sidebar.add(exitButton);

        sidebar.add(
                Box.createVerticalStrut(20)
        );

        JLabel footer =
                new JLabel(
                        "Luxury • Comfort • Service"
                );

        footer.setForeground(
                new Color(220, 170, 190)
        );

        footer.setFont(
                new Font(
                        "Segoe UI",
                        Font.ITALIC,
                        10
                )
        );

        footer.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        sidebar.add(footer);

        sidebar.add(
                Box.createVerticalStrut(15)
        );

        return sidebar;
    }

    private JPanel createContent() {

        JPanel content =
                new JPanel(new BorderLayout());

        content.setBackground(LIGHT_PINK);

        content.add(
                createTopBar(),
                BorderLayout.NORTH
        );

        content.add(
                createDashboard(),
                BorderLayout.CENTER
        );

        return content;
    }

    private JPanel createTopBar() {

        JPanel panel =
                new JPanel(new BorderLayout());

        panel.setBackground(CARD_PINK);

        panel.setBorder(
                new CompoundBorder(
                        new MatteBorder(
                                0,
                                0,
                                1,
                                0,
                                SOFT_PINK
                        ),
                        new EmptyBorder(
                                20,
                                30,
                                20,
                                30
                        )
                )
        );

        JLabel title =
                new JLabel(
                        "Hotel Dashboard"
                );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        title.setForeground(NAVY);

        JLabel welcome =
                new JLabel(
                        "Manage your hotel reservations with ease"
                );

        welcome.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        welcome.setForeground(GRAY);

        JPanel text = new JPanel();

        text.setLayout(
                new BoxLayout(
                        text,
                        BoxLayout.Y_AXIS
                )
        );

        text.setBackground(CARD_PINK);

        text.add(title);

        text.add(
                Box.createVerticalStrut(5)
        );

        text.add(welcome);

        panel.add(
                text,
                BorderLayout.WEST
        );

        JLabel status =
                new JLabel(
                        "●  SYSTEM ONLINE"
                );

        status.setForeground(GREEN);

        status.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        panel.add(
                status,
                BorderLayout.EAST
        );

        return panel;
    }

    private JPanel createDashboard() {

        JPanel dashboard =
                new JPanel(
                        new BorderLayout(
                                20,
                                20
                        )
                );

        dashboard.setBackground(LIGHT_PINK);

        dashboard.setBorder(
                new EmptyBorder(
                        20,
                        30,
                        30,
                        30
                )
        );

        JPanel stats =
                new JPanel(
                        new GridLayout(
                                1,
                                4,
                                15,
                                0
                        )
                );

        stats.setBackground(LIGHT_PINK);

        totalRoomsLabel =
                new JLabel("0");

        availableRoomsLabel =
                new JLabel("0");

        bookedRoomsLabel =
                new JLabel("0");

        reservationsLabel =
                new JLabel("0");

        stats.add(
                createStatCard(
                        "TOTAL ROOMS",
                        totalRoomsLabel,
                        PINK
                )
        );

        stats.add(
                createStatCard(
                        "AVAILABLE",
                        availableRoomsLabel,
                        GREEN
                )
        );

        stats.add(
                createStatCard(
                        "BOOKED",
                        bookedRoomsLabel,
                        RED
                )
        );

        stats.add(
                createStatCard(
                        "RESERVATIONS",
                        reservationsLabel,
                        GOLD
                )
        );

        dashboard.add(
                stats,
                BorderLayout.NORTH
        );

        JPanel lower =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                20,
                                0
                        )
                );

        lower.setBackground(LIGHT_PINK);

        lower.add(createBookingCard());

        lower.add(createRoomCard());

        dashboard.add(
                lower,
                BorderLayout.CENTER
        );

        return dashboard;
    }

    private JPanel createStatCard(
            String title,
            JLabel number,
            Color color) {

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(CARD_PINK);

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                SOFT_PINK,
                                1
                        ),
                        new EmptyBorder(
                                15,
                                20,
                                15,
                                20
                        )
                )
        );

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setForeground(GRAY);

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        number.setForeground(color);

        number.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        31
                )
        );

        card.add(
                titleLabel,
                BorderLayout.NORTH
        );

        card.add(
                number,
                BorderLayout.CENTER
        );

        return card;
    }

    private JPanel createBookingCard() {

        JPanel card =
                new JPanel(new BorderLayout());

        card.setBackground(CARD_PINK);

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                SOFT_PINK,
                                1
                        ),
                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );

        JPanel header = new JPanel();

        header.setLayout(
                new BoxLayout(
                        header,
                        BoxLayout.Y_AXIS
                )
        );

        header.setBackground(CARD_PINK);

        JLabel title =
                new JLabel(
                        "♥  New Reservation"
                );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        21
                )
        );

        title.setForeground(DARK_PINK);

        JLabel description =
                new JLabel(
                        "Enter guest information below"
                );

        description.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        description.setForeground(GRAY);

        header.add(title);

        header.add(
                Box.createVerticalStrut(5)
        );

        header.add(description);

        card.add(
                header,
                BorderLayout.NORTH
        );

        JPanel formPanel = new JPanel();

        formPanel.setBackground(CARD_PINK);

        formPanel.setLayout(
                new BoxLayout(
                        formPanel,
                        BoxLayout.Y_AXIS
                )
        );

        formPanel.setBorder(
                new EmptyBorder(
                        15,
                        0,
                        10,
                        5
                )
        );

        nameField = createField();

        phoneField = createField();

        emailField = createField();

        checkInField = createField();

        checkOutField = createField();

        guestsField = createField();

        roomTypeCombo =
                new JComboBox<>(
                        new String[]{
                                "Standard",
                                "Deluxe",
                                "Suite"
                        }
                );

        roomTypeCombo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        roomTypeCombo.setBackground(Color.WHITE);

        roomTypeCombo.setForeground(Color.BLACK);

        roomTypeCombo.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        35
                )
        );

        addField(
                formPanel,
                "Guest Name",
                nameField
        );

        addField(
                formPanel,
                "Phone Number",
                phoneField
        );

        addField(
                formPanel,
                "Email Address",
                emailField
        );

        addField(
                formPanel,
                "Room Type",
                roomTypeCombo
        );

        addField(
                formPanel,
                "Check-in (DD/MM/YYYY)",
                checkInField
        );

        addField(
                formPanel,
                "Check-out (DD/MM/YYYY)",
                checkOutField
        );

        addField(
                formPanel,
                "Number of Guests",
                guestsField
        );

        JButton searchButton =
                createMainButton(
                        "⌕  SEARCH AVAILABLE ROOMS",
                        DARK_PINK
                );

        searchButton.setForeground(Color.BLACK);

        searchButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        searchButton.addActionListener(
                e -> searchRooms()
        );

        formPanel.add(
                Box.createVerticalStrut(5)
        );

        formPanel.add(searchButton);

        formPanel.add(
                Box.createVerticalStrut(15)
        );

        JScrollPane scrollPane =
                new JScrollPane(formPanel);

        scrollPane.setBorder(null);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(16);

        card.add(
                scrollPane,
                BorderLayout.CENTER
        );

        return card;
    }

    private JPanel createRoomCard() {

        JPanel card =
                new JPanel(
                        new BorderLayout(
                                10,
                                15
                        )
                );

        card.setBackground(CARD_PINK);

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                SOFT_PINK,
                                1
                        ),
                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );

        JLabel title =
                new JLabel(
                        "♛  Available Rooms"
                );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        21
                )
        );

        title.setForeground(DARK_PINK);

        card.add(
                title,
                BorderLayout.NORTH
        );

        roomModel =
                new DefaultTableModel(
                        new Object[]{
                                "Room",
                                "Type",
                                "Price",
                                "Status"
                        },
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };

        roomTable =
                new JTable(roomModel);

        roomTable.setRowHeight(34);

        roomTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        roomTable.setGridColor(SOFT_PINK);

        roomTable.setSelectionBackground(SOFT_PINK);

        roomTable.setSelectionForeground(Color.BLACK);

        roomTable.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                13
                        )
                );

        roomTable.getTableHeader()
                .setBackground(SOFT_PINK);

        roomTable.getTableHeader()
                .setForeground(Color.BLACK);

        roomTable.getTableHeader()
                .setOpaque(true);

        JScrollPane tableScroll =
                new JScrollPane(roomTable);

        tableScroll.setBorder(
                new LineBorder(SOFT_PINK)
        );

        card.add(
                tableScroll,
                BorderLayout.CENTER
        );

        JButton bookButton =
                createMainButton(
                        "♥  BOOK SELECTED ROOM",
                        GOLD
                );

        bookButton.setForeground(Color.BLACK);

        bookButton.addActionListener(
                e -> bookRoom()
        );

        card.add(
                bookButton,
                BorderLayout.SOUTH
        );

        return card;
    }

    private void searchRooms() {

        String type =
                roomTypeCombo
                        .getSelectedItem()
                        .toString();

        roomModel.setRowCount(0);

        List<Room> rooms =
                hotel.searchAvailableRooms(type);

        for (Room room : rooms) {

            roomModel.addRow(
                    new Object[]{
                            room.getRoomNumber(),
                            room.getRoomType(),
                            "Rs. "
                                    + room.getPrice()
                                    + " / night",
                            "● AVAILABLE"
                    }
            );
        }

        if (rooms.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No "
                            + type
                            + " rooms are currently available.",
                    "No Rooms Available",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void bookRoom() {

        int row =
                roomTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a room from the table first.",
                    "Select Room",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (nameField.getText()
                .trim()
                .isEmpty()
                || phoneField.getText()
                .trim()
                .isEmpty()
                || emailField.getText()
                .trim()
                .isEmpty()
                || checkInField.getText()
                .trim()
                .isEmpty()
                || checkOutField.getText()
                .trim()
                .isEmpty()
                || guestsField.getText()
                .trim()
                .isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all guest and booking details.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            int roomNumber =
                    Integer.parseInt(
                            roomModel
                                    .getValueAt(
                                            row,
                                            0
                                    )
                                    .toString()
                    );

            int guests =
                    Integer.parseInt(
                            guestsField
                                    .getText()
                                    .trim()
                    );

            if (guests <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Number of guests must be greater than zero.",
                        "Invalid Number",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            LocalDate checkIn =
                    parseDate(
                            checkInField
                                    .getText()
                                    .trim()
                    );

            LocalDate checkOut =
                    parseDate(
                            checkOutField
                                    .getText()
                                    .trim()
                    );

            if (checkIn == null
                    || checkOut == null) {

                return;
            }

            if (!checkOut.isAfter(checkIn)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Check-out date must be after check-in date.",
                        "Invalid Dates",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            long nights =
                    ChronoUnit.DAYS.between(
                            checkIn,
                            checkOut
                    );

            Room selectedRoom = null;

            for (Room room :
                    hotel.getRooms()) {

                if (room.getRoomNumber()
                        == roomNumber) {

                    selectedRoom = room;

                    break;
                }
            }

            if (selectedRoom == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Room could not be found.",
                        "Booking Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            if (!selectedRoom.isAvailable()) {

                JOptionPane.showMessageDialog(
                        this,
                        "This room is no longer available.",
                        "Booking Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            Guest guest =
                    new Guest(
                            nameField
                                    .getText()
                                    .trim(),
                            phoneField
                                    .getText()
                                    .trim(),
                            emailField
                                    .getText()
                                    .trim()
                    );

            String reservationId =
                    hotel.generateReservationId();

            double totalAmount =
                    selectedRoom.getPrice()
                            * nights;

            Reservation reservation =
                    new Reservation(
                            reservationId,
                            guest,
                            selectedRoom,
                            checkInField
                                    .getText()
                                    .trim(),
                            checkOutField
                                    .getText()
                                    .trim(),
                            guests,
                            totalAmount
                    );

            if (hotel.bookRoom(selectedRoom)) {

                hotel.addReservation(
                        reservation
                );

                FileManager.saveReservation(
                        reservation
                );

                JOptionPane.showMessageDialog(
                        this,

                        "♥  RESERVATION CONFIRMED!\n\n"
                                + "Reservation ID: "
                                + reservationId

                                + "\nGuest: "
                                + guest.getName()

                                + "\nRoom: "
                                + selectedRoom
                                .getRoomNumber()

                                + "\nType: "
                                + selectedRoom
                                .getRoomType()

                                + "\nCheck-in: "
                                + checkInField
                                .getText()

                                + "\nCheck-out: "
                                + checkOutField
                                .getText()

                                + "\nNights: "
                                + nights

                                + "\nGuests: "
                                + guests

                                + "\nAmount: Rs. "
                                + totalAmount,

                        "Booking Successful",

                        JOptionPane.INFORMATION_MESSAGE
                );

                clearFields();

                searchRooms();

                updateStatistics();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid number of guests.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private LocalDate parseDate(String date) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd/MM/yyyy"
                );

        try {

            return LocalDate.parse(
                    date,
                    formatter
            );

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter date in DD/MM/YYYY format.",
                    "Invalid Date",
                    JOptionPane.WARNING_MESSAGE
            );

            return null;
        }
    }

    private void showReservations() {

        JFrame frame =
                new JFrame(
                        "♥  Reservation Management"
                );

        frame.setSize(1100, 550);

        frame.setLocationRelativeTo(this);

        frame.setLayout(
                new BorderLayout()
        );

        String[] columns = {
                "Reservation ID",
                "Guest",
                "Room",
                "Type",
                "Check-in",
                "Check-out",
                "Amount",
                "Payment"
        };

        DefaultTableModel model =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };

        for (Reservation r :
                hotel.getReservations()) {

            model.addRow(
                    new Object[]{
                            r.getReservationId(),
                            r.getGuest().getName(),
                            r.getRoom()
                                    .getRoomNumber(),
                            r.getRoom()
                                    .getRoomType(),
                            r.getCheckIn(),
                            r.getCheckOut(),
                            "Rs. "
                                    + r.getTotalAmount(),
                            r.getPaymentStatus()
                    }
            );
        }

        JTable table =
                new JTable(model);

        table.setRowHeight(32);

        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        table.setSelectionBackground(SOFT_PINK);

        table.setSelectionForeground(Color.BLACK);

        table.getTableHeader()
                .setBackground(SOFT_PINK);

        table.getTableHeader()
                .setForeground(Color.BLACK);

        table.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                13
                        )
                );

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        frame.add(
                scrollPane,
                BorderLayout.CENTER
        );

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                10
                        )
                );

        bottomPanel.setBackground(CARD_PINK);

        JButton detailsButton =
                createMainButton(
                        "VIEW DETAILS",
                        DARK_PINK
                );

        detailsButton.setForeground(Color.BLACK);

        detailsButton.addActionListener(
                e -> {

                    int row =
                            table.getSelectedRow();

                    if (row == -1) {

                        JOptionPane.showMessageDialog(
                                frame,
                                "Please select a reservation first.",
                                "Select Reservation",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }

                    String id =
                            model.getValueAt(
                                    row,
                                    0
                            ).toString();

                    showReservationDetails(
                            id
                    );
                }
        );

        JButton cancelButton =
                createMainButton(
                        "CANCEL RESERVATION",
                        RED
                );

        cancelButton.setForeground(Color.BLACK);

        cancelButton.addActionListener(
                e -> {

                    int row =
                            table.getSelectedRow();

                    if (row == -1) {

                        JOptionPane.showMessageDialog(
                                frame,
                                "Please select a reservation to cancel.",
                                "Select Reservation",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }

                    String id =
                            model.getValueAt(
                                    row,
                                    0
                            ).toString();

                    int answer =
                            JOptionPane.showConfirmDialog(
                                    frame,
                                    "Are you sure you want to cancel reservation "
                                            + id
                                            + "?",
                                    "Confirm Cancellation",
                                    JOptionPane.YES_NO_OPTION,
                                    JOptionPane.QUESTION_MESSAGE
                            );

                    if (answer
                            == JOptionPane.YES_OPTION) {

                        if (hotel.cancelReservation(id)) {

                            JOptionPane.showMessageDialog(
                                    frame,
                                    "Reservation "
                                            + id
                                            + " has been cancelled successfully.",
                                    "Reservation Cancelled",
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                            frame.dispose();

                            updateStatistics();

                            searchRooms();

                        } else {

                            JOptionPane.showMessageDialog(
                                    frame,
                                    "Reservation could not be cancelled.",
                                    "Cancellation Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }
                    }
                }
        );

        JButton closeButton =
                createMainButton(
                        "CLOSE",
                        GOLD
                );

        closeButton.setForeground(Color.BLACK);

        closeButton.addActionListener(
                e -> frame.dispose()
        );

        bottomPanel.add(detailsButton);

        bottomPanel.add(cancelButton);

        bottomPanel.add(closeButton);

        frame.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        frame.setVisible(true);
    }

    private void showReservationDetails(
            String reservationId) {

        Reservation r =
                hotel.findReservation(
                        reservationId
                );

        if (r == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Reservation not found.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String details =
                "♥  RESERVATION DETAILS\n\n"
                        + "Reservation ID: "
                        + r.getReservationId()

                        + "\n\nGuest Name: "
                        + r.getGuest().getName()

                        + "\nPhone: "
                        + r.getGuest().getPhone()

                        + "\nEmail: "
                        + r.getGuest().getEmail()

                        + "\n\nRoom Number: "
                        + r.getRoom().getRoomNumber()

                        + "\nRoom Type: "
                        + r.getRoom().getRoomType()

                        + "\nPrice/Night: Rs. "
                        + r.getRoom().getPrice()

                        + "\n\nCheck-in: "
                        + r.getCheckIn()

                        + "\nCheck-out: "
                        + r.getCheckOut()

                        + "\nGuests: "
                        + r.getNumberOfGuests()

                        + "\nTotal Amount: Rs. "
                        + r.getTotalAmount()

                        + "\nPayment Status: "
                        + r.getPaymentStatus();

        JOptionPane.showMessageDialog(
                this,
                details,
                "Booking Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void processPayment() {

        if (hotel.getReservations().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "There are no reservations available for payment.",
                    "Payment",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        String id =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Reservation ID:",
                        "♥  Payment",
                        JOptionPane.QUESTION_MESSAGE
                );

        if (id == null
                || id.trim().isEmpty()) {

            return;
        }

        Reservation reservation =
                hotel.findReservation(
                        id.trim()
                );

        if (reservation == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Reservation ID was not found.",
                    "Payment Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        if (reservation.getPaymentStatus()
                .equalsIgnoreCase("Paid")) {

            JOptionPane.showMessageDialog(
                    this,
                    "This reservation has already been paid.",
                    "Payment",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        String[] methods = {
                "Cash",
                "Credit Card",
                "Debit Card",
                "UPI"
        };

        String method =
                (String)
                        JOptionPane.showInputDialog(
                                this,
                                "Select payment method:",
                                "♥  Payment",
                                JOptionPane.QUESTION_MESSAGE,
                                null,
                                methods,
                                methods[0]
                        );

        if (method == null) {
            return;
        }

        Payment payment =
                new Payment(
                        reservation.getTotalAmount(),
                        method
                );

        if (payment.processPayment()) {

            reservation.setPaymentStatus(
                    "Paid"
            );

            hotel.updateReservationFile();

            JOptionPane.showMessageDialog(
                    this,

                    "♥  PAYMENT SUCCESSFUL!\n\n"
                            + "Reservation: "
                            + reservation
                            .getReservationId()

                            + "\nAmount: Rs. "
                            + reservation
                            .getTotalAmount()

                            + "\nMethod: "
                            + method,

                    "Payment Completed",

                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void updateStatistics() {

        int total =
                hotel.getRooms().size();

        int available = 0;

        for (Room room :
                hotel.getRooms()) {

            if (room.isAvailable()) {
                available++;
            }
        }

        int booked =
                total - available;

        int reservations =
                hotel.getReservations().size();

        if (totalRoomsLabel != null) {

            totalRoomsLabel.setText(
                    String.valueOf(total)
            );

            availableRoomsLabel.setText(
                    String.valueOf(available)
            );

            bookedRoomsLabel.setText(
                    String.valueOf(booked)
            );

            reservationsLabel.setText(
                    String.valueOf(reservations)
            );
        }
    }

    private void showDashboard() {

        updateStatistics();

        JOptionPane.showMessageDialog(
                this,
                "Dashboard refreshed successfully ♥",
                "Dashboard",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void clearFields() {

        nameField.setText("");

        phoneField.setText("");

        emailField.setText("");

        checkInField.setText("");

        checkOutField.setText("");

        guestsField.setText("");

        roomTypeCombo.setSelectedIndex(0);
    }

    private void confirmExit() {

        int answer =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to exit?",
                        "Exit Hotel Reservation System",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (answer
                == JOptionPane.YES_OPTION) {

            System.exit(0);
        }
    }

    private JTextField createField() {

        JTextField field =
                new JTextField();

        field.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        field.setBackground(Color.WHITE);

        field.setForeground(DARK_TEXT);

        field.setCaretColor(DARK_PINK);

        field.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(
                                        235,
                                        170,
                                        195
                                )
                        ),
                        new EmptyBorder(
                                6,
                                9,
                                6,
                                9
                        )
                )
        );

        field.setPreferredSize(
                new Dimension(
                        200,
                        34
                )
        );

        field.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        34
                )
        );

        return field;
    }

    private void addField(
            JPanel panel,
            String label,
            JComponent component) {

        JLabel title =
                new JLabel(label);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        title.setForeground(DARK_TEXT);

        panel.add(title);

        panel.add(
                Box.createVerticalStrut(3)
        );

        panel.add(component);

        panel.add(
                Box.createVerticalStrut(7)
        );
    }

    private JButton createMainButton(
            String text,
            Color color) {

        JButton button =
                new JButton(text);

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        12
                )
        );

        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(
                        12,
                        15,
                        12,
                        15
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    private JButton createSidebarButton(
            String text) {

        JButton button =
                new JButton(text);

        button.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        button.setMaximumSize(
                new Dimension(
                        205,
                        45
                )
        );

        button.setBackground(NAVY);

        button.setForeground(Color.BLACK);

        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(
                        10,
                        20,
                        10,
                        10
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        button.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            java.awt.event.MouseEvent e) {

                        button.setBackground(
                                DARK_PINK
                        );

                        button.setForeground(
                                Color.WHITE
                        );
                    }

                    @Override
                    public void mouseExited(
                            java.awt.event.MouseEvent e) {

                        button.setBackground(
                                NAVY
                        );

                        button.setForeground(
                                Color.BLACK
                        );
                    }
                }
        );

        return button;
    }

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                () -> {

                    try {

                        UIManager.setLookAndFeel(
                                UIManager
                                        .getSystemLookAndFeelClassName()
                        );

                    } catch (Exception e) {

                        e.printStackTrace();
                    }

                    new HotelGUI()
                            .setVisible(true);
                }
        );
    }
}