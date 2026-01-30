/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package librarymanagementsystemapp;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author user
 */

// Abstract class representing a library item

import javafx.scene.control.*;
import javafx.scene.layout.*;
// Abstract class representing a Library Item
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Abstract class representing a Library Item
abstract class LibraryItem {
    private String title;
    private int year;
    private boolean borrowed;

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
        this.borrowed = false;
    }

    public abstract String borrowSummary();

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }
}

// Book class extending LibraryItem
class Book extends LibraryItem {
    private String author;
    private String publisher;
    private static int quantity = 0;

    public Book(String title, int year, String author, String publisher) {
        super(title, year);
        this.author = author;
        this.publisher = publisher;
        quantity++;
    }

    @Override
    public String borrowSummary() {
        return "Book borrowed: " + getTitle();
    }

    // Getters
    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public static int getQuantity() {
        return quantity;
    }
}

// Journal class extending LibraryItem
class Journal extends LibraryItem {
    private int vol;
    private int issue;
    private static int quantity = 0;

    public Journal(String title, int year, int vol, int issue) {
        super(title, year);
        this.vol = vol;
        this.issue = issue;
        quantity++;
    }

    @Override
    public String borrowSummary() {
        return "Journal borrowed: " + getTitle();
    }

    // Getters
    public int getVol() {
        return vol;
    }

    public int getIssue() {
        return issue;
    }

    public static int getQuantity() {
        return quantity;
    }
}

// User class
class User {
    private String userID;
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String email;
    private String userType;
    private String publisher; // New field

    public User(String userID, String firstName, String lastName, String username, String password, String email, String userType, String publisher) {
        this.userID = userID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.email = email;
        this.userType = userType;
        this.publisher = publisher;
    }

    // Getters
    public String getUserID() {
        return userID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getUserType() {
        return userType;
    }
    
    public String getPublisher() {
        return publisher;
    }
}

// Interface for library actions
interface LibraryAction {
    void performAction(List<LibraryItem> items);
}

// Concrete action class for showing items
class ShowItemsAction implements LibraryAction {
    @Override
    public void performAction(List<LibraryItem> items) {
        for (LibraryItem item : items) {
            System.out.println(item.getTitle() + " - " + item.getYear());
        }
    }
}

// Concrete action class for adding an item
class AddItemAction implements LibraryAction {
    @Override
    public void performAction(List<LibraryItem> items) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Enter item title:");
        dialog.showAndWait().ifPresent(title -> {
            TextInputDialog yearDialog = new TextInputDialog();
            yearDialog.setHeaderText("Enter item year:");
            yearDialog.showAndWait().ifPresent(year -> {
                int itemYear = Integer.parseInt(year);
                items.add(new Book(title, itemYear, "Unknown", "Unknown")); // For simplicity, setting author and publisher as "Unknown"
                System.out.println("Book added: " + title);
            });
        });
    }
}

// Concrete action class for removing an item
class RemoveItemAction implements LibraryAction {
    @Override
    public void performAction(List<LibraryItem> items) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Enter item title to remove:");
        dialog.showAndWait().ifPresent(title -> {
            items.removeIf(item -> item.getTitle().equals(title));
            System.out.println("Item removed: " + title);
        });
    }
}



// Concrete action class for searching an item
class SearchItemAction implements LibraryAction {
    @Override
    public void performAction(List<LibraryItem> items) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Enter item title to search:");
        dialog.showAndWait().ifPresent(title -> {
            for (LibraryItem item : items) {
                if (item.getTitle().equals(title)) {
                    System.out.println("Item found: " + item.getTitle());
                    return;
                }
            }
            System.out.println("Item not found: " + title);
        });
    }
}

// Main application class
public class LibraryManagementSystemApp extends Application {

    private Stage primaryStage;
    private List<LibraryItem> items = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        showLoginScreen();
    }

    private void showLoginScreen() {
        BorderPane loginPane = new BorderPane();
        TextField usernameField = new TextField();
        PasswordField passwordField = new PasswordField();
        Button loginButton = new Button("Login");
        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            if (username.equals("admin") && password.equals("admin")) {
                showAdminMainMenu();
            } else if (username.equals("customer") && password.equals("customer")) {
                showCustomerMenu();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid username or password");
                alert.showAndWait();
            }
        });

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(20));
        gridPane.add(new Label("Username:"), 0, 0);
        gridPane.add(usernameField, 1, 0);
        gridPane.add(new Label("Password:"), 0, 1);
        gridPane.add(passwordField, 1, 1);
        gridPane.add(loginButton, 1, 2);

        loginPane.setCenter(gridPane);
        Scene scene = new Scene(loginPane, 400, 200);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Library Management System - Login");
        primaryStage.show();
    }

    private void showAdminMainMenu() {
        BorderPane adminMenuPane = new BorderPane();
        Button showItemsButton = new Button("Show Items");
        Button addItemButton = new Button("Add Item");
        Button removeItemButton = new Button("Remove Item");
        Button searchItemButton = new Button("Search Item");
        Button exitButtonAdmin = new Button("Exit");

        showItemsButton.setOnAction(e -> showItemsScene());
        addItemButton.setOnAction(e -> addItemScene());
        removeItemButton.setOnAction(e -> {
            new RemoveItemAction().performAction(items);
        });
        searchItemButton.setOnAction(e -> {
            new SearchItemAction().performAction(items);
        });
        exitButtonAdmin.setOnAction(e -> primaryStage.close());

        VBox vBox = new VBox(10, showItemsButton, addItemButton, removeItemButton, searchItemButton, exitButtonAdmin);
        vBox.setPadding(new Insets(20));
        adminMenuPane.setCenter(vBox);

        Scene scene = new Scene(adminMenuPane, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Admin Main Menu");
    }

    private void showCustomerMenu() {
        BorderPane customerMenuPane = new BorderPane();
        Button showItemsButton = new Button("Show Items");
        Button searchItemButton = new Button("Search Item");
        Button borrowItemButton = new Button("Borrow Item");
        Button exitButtonCustomer = new Button("Exit");

        showItemsButton.setOnAction(e -> {
            new ShowItemsAction().performAction(items);
        });
        searchItemButton.setOnAction(e -> {
            new SearchItemAction().performAction(items);
        });
       borrowItemButton.setOnAction(e -> borrowItemAction());
        exitButtonCustomer.setOnAction(e -> primaryStage.close());

        VBox vBox = new VBox(10, showItemsButton, searchItemButton, borrowItemButton, exitButtonCustomer);
        vBox.setPadding(new Insets(20));
        customerMenuPane.setCenter(vBox);

        Scene scene = new Scene(customerMenuPane, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Customer Menu");
        primaryStage.show();
    }

    private void borrowItemAction() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Enter item title to borrow:");
        dialog.showAndWait().ifPresent(title -> {
            LibraryItem itemToBorrow = null;
            for (LibraryItem item : items) {
                if (item.getTitle().equals(title) && !item.isBorrowed()) {
                    itemToBorrow = item;
                    break;
                }
            }
            if (itemToBorrow != null) {
                itemToBorrow.setBorrowed(true);
                System.out.println(itemToBorrow.borrowSummary());
            } else {
                System.out.println("Item not available for borrowing or not found: " + title);
            }
        });
    }
    
     private void showItemsScene() {
        VBox itemsPane = new VBox(10);
        itemsPane.setPadding(new Insets(20));

        for (LibraryItem item : items) {
            Label itemLabel = new Label(item.getTitle() + " - " + item.getYear());
            itemsPane.getChildren().add(itemLabel);
        }

        Button backButton = new Button("Back");
        backButton.setOnAction(e -> showAdminMainMenu());
        itemsPane.getChildren().add(backButton);

        Scene scene = new Scene(itemsPane, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Items List");
    }

 private void addItemScene() {
    BorderPane addItemPane = new BorderPane();
    TextField titleField = new TextField();
    TextField authorField = new TextField();
    TextField publisherField = new TextField();
    TextField yearField = new TextField();
    RadioButton bookRadioButton = new RadioButton("Book");
    RadioButton journalRadioButton = new RadioButton("Journal");
    ToggleGroup toggleGroup = new ToggleGroup();
    bookRadioButton.setToggleGroup(toggleGroup);
    journalRadioButton.setToggleGroup(toggleGroup);
    Button addButton = new Button("Add");
    Button loadButton = new Button("Load File");
    Button backButton = new Button("Back");

    VBox fieldsBox = new VBox(10);
    fieldsBox.setPadding(new Insets(20));
    fieldsBox.getChildren().addAll(
            new Label("Title:"), titleField,
            new Label("Author:"), authorField,
            new Label("Publisher:"), publisherField,
            new Label("Year:"), yearField,
            new Label("Item Type:"), bookRadioButton, journalRadioButton
    );

    addButton.setOnAction(e -> {
        String title = titleField.getText();
        String author = authorField.getText();
        String publisher = publisherField.getText();
        int year = Integer.parseInt(yearField.getText());
        if (bookRadioButton.isSelected()) {
            items.add(new Book(title, year, author, publisher));
            System.out.println("Book added: " + title + " (Author: " + author + ", Publisher: " + publisher + ")");
        } else if (journalRadioButton.isSelected()) {
            // Here you can add the logic to create a Journal object
            System.out.println("Journal added: " + title);
        } else {
            System.out.println("Please select an item type.");
        }
    });

    loadButton.setOnAction(e -> loadFile());

    backButton.setOnAction(e -> showAdminMainMenu());

    addItemPane.setCenter(fieldsBox);
    addItemPane.setBottom(new HBox(10, addButton, loadButton, backButton));
    Scene scene = new Scene(addItemPane, 400, 300);
    primaryStage.setScene(scene);
    primaryStage.setTitle("Add Item");
}



    private void loadFile() {
    FileChooser fileChooser = new FileChooser();
    fileChooser.setTitle("Open Items File");
    File file = fileChooser.showOpenDialog(primaryStage);
    if (file != null) {
        String fileName = file.getName();
        String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
        System.out.println("File added: " + fileName + " (Type: " + fileType + ")");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String type = parts[0];
                    String title = parts[1];
                    int year = Integer.parseInt(parts[2]);
                    String author = parts[3];
                    String publisher = parts[4];
                    if (type.equals("Book")) {
                        items.add(new Book(title, year, author, publisher));
                    } else if (type.equals("Journal")) {
                        // Add Journal class implementation if needed
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


    public static void main(String[] args) {
        launch(args);
    }
}

