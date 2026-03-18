package com.example.management;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    ObservableList<Employee> data = FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Employee Management System");

        GridPane loginGrid = new GridPane();
        loginGrid.setAlignment(Pos.CENTER);
        loginGrid.setHgap(10);
        loginGrid.setVgap(10);
        loginGrid.setPadding(new Insets(25));

        Label userLabel = new Label("Username:");
        TextField userField = new TextField();

        Label passLabel = new Label("Password:");
        PasswordField passField = new PasswordField();

        Button loginButton = new Button("Sign In");
        Label errorLabel = new Label("");

        loginGrid.add(userLabel, 0, 0);
        loginGrid.add(userField, 1, 0);
        loginGrid.add(passLabel, 0, 1);
        loginGrid.add(passField, 1, 1);
        loginGrid.add(loginButton, 1, 2);
        loginGrid.add(errorLabel, 1, 3);

        Scene loginScene = new Scene(loginGrid, 350, 250);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(10);
        formGrid.setPadding(new Insets(20));

        TextField idField = new TextField();
        TextField nameField = new TextField();
        TextField departmentField = new TextField();
        TextField salaryField = new TextField();
        TextField emailField = new TextField();

        CheckBox fullTimeBox = new CheckBox("Full Time");

        ChoiceBox<String> roleChoice = new ChoiceBox<>();
        roleChoice.getItems().addAll("Manager", "Staff", "Intern");
        roleChoice.getSelectionModel().selectFirst();

        formGrid.add(new Label("ID:"), 0, 0);
        formGrid.add(idField, 1, 0);

        formGrid.add(new Label("Name:"), 0, 1);
        formGrid.add(nameField, 1, 1);

        formGrid.add(new Label("Department:"), 0, 2);
        formGrid.add(departmentField, 1, 2);

        formGrid.add(new Label("Salary:"), 0, 3);
        formGrid.add(salaryField, 1, 3);

        formGrid.add(new Label("Email:"), 0, 4);
        formGrid.add(emailField, 1, 4);

        formGrid.add(new Label("Employment:"), 0, 5);
        formGrid.add(fullTimeBox, 1, 5);

        formGrid.add(new Label("Role:"), 0, 6);
        formGrid.add(roleChoice, 1, 6);

        Button addButton = new Button("Add Employee");
        Label formMessage = new Label("");

        TableView<Employee> table = new TableView<>();

        TableColumn<Employee, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Employee, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Employee, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));

        TableColumn<Employee, String> salaryCol = new TableColumn<>("Salary");
        salaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));

        TableColumn<Employee, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Employee, String> fullTimeCol = new TableColumn<>("Full Time");
        fullTimeCol.setCellValueFactory(new PropertyValueFactory<>("fullTime"));

        TableColumn<Employee, String> roleCol = new TableColumn<>("Role");
        roleCol.setCellValueFactory(new PropertyValueFactory<>("role"));

        table.getColumns().addAll(idCol, nameCol, deptCol, salaryCol, emailCol, fullTimeCol, roleCol);
        table.setItems(data);

        VBox mainLayout = new VBox(15);
        mainLayout.setPadding(new Insets(20));
        mainLayout.getChildren().addAll(formGrid, addButton, formMessage, table);

        Scene mainScene = new Scene(mainLayout, 800, 500);

        Label welcomeLabel = new Label("Welcome admin!");
        StackPane secondRoot = new StackPane();
        secondRoot.getChildren().add(welcomeLabel);

        Scene secondScene = new Scene(secondRoot, 250, 150);

        Stage secondStage = new Stage();
        secondStage.setTitle("Welcome");
        secondStage.setScene(secondScene);

        loginButton.setOnAction(e -> {
            String username = userField.getText();
            String password = passField.getText();

            if (username.equals("") || password.equals("")) {
                errorLabel.setText("Username and password are required!");
            } else if (!username.equals("admin") || !password.equals("123456")) {
                errorLabel.setText("Incorrect username or password!");
            } else {
                primaryStage.setScene(mainScene);
                secondStage.show();
            }
        });

        addButton.setOnAction(e -> {
            String id = idField.getText();
            String name = nameField.getText();
            String department = departmentField.getText();
            String salary = salaryField.getText();
            String email = emailField.getText();
            String fullTime = fullTimeBox.isSelected() ? "Yes" : "No";
            String role = roleChoice.getValue();

            if (id.isEmpty() || name.isEmpty() || department.isEmpty()
                    || salary.isEmpty() || email.isEmpty() || role.isEmpty()) {
                formMessage.setText("Please fill all fields.");
            } else {
                data.add(new Employee(id, name, department, salary, email, fullTime, role));
                formMessage.setText("Employee added successfully.");

                idField.clear();
                nameField.clear();
                departmentField.clear();
                salaryField.clear();
                emailField.clear();
                fullTimeBox.setSelected(false);
                roleChoice.getSelectionModel().selectFirst();
            }
        });

        primaryStage.setScene(loginScene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}