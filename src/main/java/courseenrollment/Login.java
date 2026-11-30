package courseenrollment;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Login extends Application {
    private final DBUtil db = new DBUtil();

    @Override
    public void start(Stage primaryStage) {
        TextField userField = new TextField();
        PasswordField passField = new PasswordField();
        TextField studentIdField = new TextField();
        userField.setPromptText("Database Username");
        passField.setPromptText("Database Password");
        studentIdField.setPromptText("Student ID");
        Label messageLabel = new Label();
        Button loginButton = new Button("Login");
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(new Label("Student Login"),
                new Label("Database ID:"), userField,
                new Label("Database Password:"), passField,
                new Label("Student ID:"), studentIdField, loginButton, messageLabel);

        loginButton.setOnAction(e -> {
            try {
                db.connect(userField.getText().trim(), passField.getText());
                String studentId = studentIdField.getText().trim();
                if (db.studentExists(studentId)) {
                    new CourseRegistration(db, studentId).show();
                    primaryStage.close();
                } else {
                    db.close();
                    messageLabel.setText("Student ID was not found.");
                }
            } catch (Exception ex) {
                try { db.close(); } catch (Exception ignored) {}
                messageLabel.setText("Login error. Check database settings.");
            }
        });
        primaryStage.setTitle("Course Enrollment Manager | Login");
        primaryStage.setScene(new Scene(root, 350, 350));
        primaryStage.show();
    }

    @Override
    public void stop() throws Exception { db.close(); }
    public static void main(String[] args) { launch(args); }
}
