import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// --- DATA MODEL ---
class Room {
    private final int roomNumber;
    private final String roomType;
    private final double price;
    private boolean isAvailable;
    private String guestName = "-";
    private String guestContact = "-";

    public Room(int roomNumber, String roomType, double price, boolean isAvailable) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    // GETTERS (Required for TableView to show data)
    public int getRoomNumber() { 
        return roomNumber; 
    }
    
    public String getRoomType() { 
        return roomType; 
    }
    
    public double getPrice() { 
        return price; 
    }
    
    public String getStatus() { 
        return isAvailable ? "✓ Available" : "✗ Occupied"; 
    }
    
    public boolean isAvailable() { 
        return isAvailable; 
    }
    
    // SETTERS & GUEST INFO
    public void setAvailable(boolean available) { 
        isAvailable = available; 
    }
    
    public String getGuestName() { 
        return guestName; 
    }
    
    public void setGuestName(String guestName) { 
        this.guestName = guestName; 
    }
    
    public String getGuestContact() { 
        return guestContact; 
    }
    
    public void setGuestContact(String guestContact) { 
        this.guestContact = guestContact; 
    }
}

// --- MAIN APP ---
public class HotelApp extends Application {
    private final List<Room> masterRoomList = new ArrayList<>();
    private final TableView<Room> table = new TableView<>();

    @Override
    public void start(Stage stage) {
        // Initialize with some demo rooms
        initializeDemoRooms();
        setupTable();

        // --- ADMIN PANEL ---
        VBox adminBox = createAdminPanel();

        // --- CLIENT PANEL ---
        VBox clientBox = createClientPanel();

        HBox topPanels = new HBox(20, adminBox, clientBox);
        topPanels.setPadding(new Insets(15));
        topPanels.setAlignment(Pos.TOP_CENTER);

        Label directoryLabel = new Label("📋 Live Room & Guest Directory:");
        directoryLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        VBox root = new VBox(10, topPanels, directoryLabel, table);
        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #1e272e;");

        ScrollPane scrollPane = new ScrollPane(table);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        VBox tableContainer = new VBox(directoryLabel, scrollPane);
        tableContainer.setPadding(new Insets(15, 15, 15, 15));
        tableContainer.setStyle("-fx-background-color: white; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        root = new VBox(10, topPanels, tableContainer);
        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #ecf0f1;");

        Scene scene = new Scene(root, 1200, 700);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("🏨 Hotel Management - Guest Registration System");
        stage.show();
    }

    private void initializeDemoRooms() {
        masterRoomList.add(new Room(101, "Single", 50.0, true));
        masterRoomList.add(new Room(102, "Double", 80.0, true));
        masterRoomList.add(new Room(103, "Deluxe", 120.0, false));
        masterRoomList.add(new Room(104, "Single", 50.0, false));
        masterRoomList.add(new Room(105, "Double", 80.0, true));
        
        // Add some guest info to occupied rooms
        masterRoomList.get(2).setGuestName("John Doe");
        masterRoomList.get(2).setGuestContact("555-0101");
        masterRoomList.get(3).setGuestName("Jane Smith");
        masterRoomList.get(3).setGuestContact("555-0102");
    }

    private VBox createAdminPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(15));
        panel.setStyle("-fx-border-color: #e74c3c; -fx-border-width: 2; -fx-background-color: #fdf2f2; -fx-border-radius: 5;");
        panel.setMaxWidth(320);
        
        Label title = new Label("👨‍💼 ADMIN CONSOLE");
        title.setStyle("-fx-font-weight: bold; -fx-font-size: 13; -fx-text-fill: #c0392b;");

        TextField rNoIn = new TextField();
        rNoIn.setPromptText("Room #");
        rNoIn.setStyle("-fx-padding: 8; -fx-font-size: 11;");

        ComboBox<String> typeIn = new ComboBox<>(FXCollections.observableArrayList("Single", "Double", "Deluxe"));
        typeIn.setPromptText("Room Type");
        typeIn.setStyle("-fx-padding: 8; -fx-font-size: 11;");

        TextField priceIn = new TextField();
        priceIn.setPromptText("Price per Night");
        priceIn.setStyle("-fx-padding: 8; -fx-font-size: 11;");

        Button addBtn = new Button("➕ Add Room");
        Button delBtn = new Button("❌ Delete Room");
        addBtn.setMaxWidth(Double.MAX_VALUE);
        delBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setStyle("-fx-padding: 10; -fx-font-size: 11; -fx-font-weight: bold;");
        delBtn.setStyle("-fx-padding: 10; -fx-font-size: 11; -fx-font-weight: bold;");

        addBtn.setOnAction(e -> handleAddRoom(rNoIn, typeIn, priceIn));
        delBtn.setOnAction(e -> handleDeleteRoom(rNoIn));

        panel.getChildren().addAll(title, 
            new Separator(javafx.geometry.Orientation.HORIZONTAL),
            rNoIn, typeIn, priceIn, addBtn, delBtn);
        return panel;
    }

    private VBox createClientPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(15));
        panel.setStyle("-fx-border-color: #010a10; -fx-border-width: 2; -fx-background-color: #ebf5fb; -fx-border-radius: 5;");
        panel.setMaxWidth(320);

        Label title = new Label("👤 CLIENT BOOKING");
        title.setStyle("-fx-font-weight: bold; -fx-font-size: 13; -fx-text-fill: #2980b9;");

        TextField nameIn = new TextField();
        nameIn.setPromptText("Guest Full Name");
        nameIn.setStyle("-fx-padding: 8; -fx-font-size: 11;");

        TextField phoneIn = new TextField();
        phoneIn.setPromptText("Phone Number");
        phoneIn.setStyle("-fx-padding: 8; -fx-font-size: 11;");

        TextField roomIn = new TextField();
        roomIn.setPromptText("Room # to Book/Check-Out");
        roomIn.setStyle("-fx-padding: 8; -fx-font-size: 11;");

        Button bookBtn = new Button("🔑 Book Now");
        Button outBtn = new Button("🚪 Check Out");
        bookBtn.setMaxWidth(Double.MAX_VALUE);
        outBtn.setMaxWidth(Double.MAX_VALUE);
        bookBtn.setStyle("-fx-padding: 10; -fx-font-size: 11; -fx-font-weight: bold;");
        outBtn.setStyle("-fx-padding: 10; -fx-font-size: 11; -fx-font-weight: bold;");

        bookBtn.setOnAction(e -> handleBooking(nameIn, phoneIn, roomIn));
        outBtn.setOnAction(e -> handleCheckOut(roomIn));

        panel.getChildren().addAll(title, 
            new Separator(javafx.geometry.Orientation.HORIZONTAL),
            nameIn, phoneIn, roomIn, bookBtn, outBtn);
        return panel;
    }

    private void handleAddRoom(TextField rNoIn, ComboBox<String> typeIn, TextField priceIn) {
        try {
            if (rNoIn.getText().isEmpty() || typeIn.getValue() == null || priceIn.getText().isEmpty()) {
                showPopup(Alert.AlertType.WARNING, "Missing Info", "Please fill in all room details.");
                return;
            }

            int roomNo = Integer.parseInt(rNoIn.getText());
            String type = typeIn.getValue();
            double price = Double.parseDouble(priceIn.getText());

            // Check if room already exists
            for (Room r : masterRoomList) {
                if (r.getRoomNumber() == roomNo) {
                    showPopup(Alert.AlertType.WARNING, "Duplicate", "Room " + roomNo + " already exists.");
                    return;
                }
            }

            masterRoomList.add(new Room(roomNo, type, price, true));
            refreshTable();
            showPopup(Alert.AlertType.INFORMATION, "✓ Success", "Room " + roomNo + " (" + type + ") has been added successfully.");
            rNoIn.clear();
            typeIn.setValue(null);
            priceIn.clear();
        } catch (NumberFormatException ex) {
            showPopup(Alert.AlertType.ERROR, "❌ Error", "Please enter valid Room Number and Price.");
        }
    }

    private void handleDeleteRoom(TextField rNoIn) {
        try {
            if (rNoIn.getText().isEmpty()) {
                showPopup(Alert.AlertType.WARNING, "Missing Info", "Please enter a Room Number.");
                return;
            }

            int rNo = Integer.parseInt(rNoIn.getText());
            boolean removed = masterRoomList.removeIf(r -> r.getRoomNumber() == rNo && r.isAvailable());
            
            if (removed) {
                refreshTable();
                showPopup(Alert.AlertType.INFORMATION, "✓ Deleted", "Room " + rNo + " was successfully removed.");
                rNoIn.clear();
            } else {
                showPopup(Alert.AlertType.WARNING, "⚠ Action Denied", "Room " + rNo + " is either occupied or doesn't exist.\n\nOccupied rooms cannot be deleted.");
            }
        } catch (NumberFormatException ex) {
            showPopup(Alert.AlertType.ERROR, "❌ Error", "Please enter a valid Room Number.");
        }
    }

    private void handleBooking(TextField nameIn, TextField phoneIn, TextField roomIn) {
        if (nameIn.getText().isEmpty() || phoneIn.getText().isEmpty() || roomIn.getText().isEmpty()) {
            showPopup(Alert.AlertType.WARNING, "⚠ Missing Info", "Please fill in all client details.");
            return;
        }

        try {
            int rNo = Integer.parseInt(roomIn.getText());
            Room selectedRoom = null;

            for (Room r : masterRoomList) {
                if (r.getRoomNumber() == rNo) {
                    selectedRoom = r;
                    break;
                }
            }

            if (selectedRoom == null) {
                showPopup(Alert.AlertType.ERROR, "❌ Not Found", "Room " + rNo + " does not exist in the system.");
                return;
            }

            if (!selectedRoom.isAvailable()) {
                showPopup(Alert.AlertType.WARNING, "❌ Unavailable", "Room " + rNo + " is already occupied.\n\nPlease select another room.");
                return;
            }

            // Show confirmation dialog
            String bookingDetails = String.format(
                "Guest Name: %s\nPhone: %s\nRoom Number: %d\nRoom Type: %s\nPrice: $%.2f per night\n\n" +
                "Do you want to confirm this booking?",
                nameIn.getText(),
                phoneIn.getText(),
                rNo,
                selectedRoom.getRoomType(),
                selectedRoom.getPrice()
            );

            Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
            confirmDialog.setTitle("🔐 Confirm Booking");
            confirmDialog.setHeaderText("Please Review Your Booking Details");
            confirmDialog.setContentText(bookingDetails);
            confirmDialog.setGraphic(null);

            Optional<ButtonType> result = confirmDialog.showAndWait();
            
            if (result.isPresent() && result.get() == ButtonType.OK) {
                // Proceed with booking
                selectedRoom.setAvailable(false);
                selectedRoom.setGuestName(nameIn.getText());
                selectedRoom.setGuestContact(phoneIn.getText());
                refreshTable();
                
                String successMessage = String.format(
                    "✓ Booking Confirmed!\n\n" +
                    "Guest: %s\nRoom: %d (%s)\nPhone: %s\n\n" +
                    "Status: Reserved Successfully!",
                    nameIn.getText(),
                    rNo,
                    selectedRoom.getRoomType(),
                    phoneIn.getText()
                );
                showPopup(Alert.AlertType.INFORMATION, "✓ Booking Confirmed", successMessage);
                
                // Clear input fields
                nameIn.clear();
                phoneIn.clear();
                roomIn.clear();
            }
            // If user clicks Cancel, nothing happens

        } catch (NumberFormatException ex) {
            showPopup(Alert.AlertType.ERROR, "❌ Error", "Please enter a valid Room Number.");
        }
    }

    private void handleCheckOut(TextField roomIn) {
        try {
            if (roomIn.getText().isEmpty()) {
                showPopup(Alert.AlertType.WARNING, "⚠ Missing Info", "Please enter a Room Number.");
                return;
            }

            int rNo = Integer.parseInt(roomIn.getText());
            Room selectedRoom = null;

            for (Room r : masterRoomList) {
                if (r.getRoomNumber() == rNo) {
                    selectedRoom = r;
                    break;
                }
            }

            if (selectedRoom == null) {
                showPopup(Alert.AlertType.ERROR, "❌ Not Found", "Room " + rNo + " does not exist in the system.");
                return;
            }

            if (selectedRoom.isAvailable()) {
                showPopup(Alert.AlertType.WARNING, "⚠ Already Empty", "Room " + rNo + " is already vacant.");
                return;
            }

            // Show confirmation dialog for check-out
            String checkOutDetails = String.format(
                "Guest Name: %s\nRoom Number: %d\n\n" +
                "Confirm check-out for this guest?",
                selectedRoom.getGuestName(),
                rNo
            );

            Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
            confirmDialog.setTitle("🚪 Confirm Check-Out");
            confirmDialog.setHeaderText("Check-Out Confirmation");
            confirmDialog.setContentText(checkOutDetails);
            confirmDialog.setGraphic(null);

            Optional<ButtonType> result = confirmDialog.showAndWait();
            
            if (result.isPresent() && result.get() == ButtonType.OK) {
                String name = selectedRoom.getGuestName();
                selectedRoom.setAvailable(true);
                selectedRoom.setGuestName("-");
                selectedRoom.setGuestContact("-");
                refreshTable();
                
                showPopup(Alert.AlertType.INFORMATION, "✓ Check-Out Complete", 
                          "Guest " + name + " has successfully checked out of Room " + rNo + ".");
                
                roomIn.clear();
            }

        } catch (NumberFormatException ex) {
            showPopup(Alert.AlertType.ERROR, "❌ Error", "Please enter a valid Room Number.");
        }
    }

    private void setupTable() {
        // Room Number Column
        TableColumn<Room, Integer> colNo = new TableColumn<>("Room #");
        colNo.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        colNo.setMinWidth(80);

        // Room Type Column
        TableColumn<Room, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        colType.setMinWidth(100);

        // Price Column
        TableColumn<Room, Double> colPrice = new TableColumn<>("Price/Night");
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colPrice.setMinWidth(100);

        // Status Column (with custom formatting)
        TableColumn<Room, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatus()));
        colStatus.setMinWidth(120);

        // Guest Name Column
        TableColumn<Room, String> colGuest = new TableColumn<>("Guest Name");
        colGuest.setCellValueFactory(new PropertyValueFactory<>("guestName"));
        colGuest.setMinWidth(150);

        // Contact Column
        TableColumn<Room, String> colContact = new TableColumn<>("Contact");
        colContact.setCellValueFactory(new PropertyValueFactory<>("guestContact"));
        colContact.setMinWidth(130);

        table.getColumns().addAll(colNo, colType, colPrice, colStatus, colGuest, colContact);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-font-size: 12;");
        table.setPrefHeight(400);
        
        refreshTable();
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(masterRoomList));
        table.refresh();
    }

    private void showPopup(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) { 
        launch(args); 
    }
}