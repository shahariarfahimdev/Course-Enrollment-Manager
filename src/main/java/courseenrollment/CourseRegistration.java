package courseenrollment;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

public class CourseRegistration {
    private final DBUtil db;
    private final String studentId;
    private final ListView<Course> myCoursesList = new ListView<>();
    private final ListView<Course> availableCoursesList = new ListView<>();

    public CourseRegistration(DBUtil db, String studentId) {
        this.db = db;
        this.studentId = studentId;
    }

    public void show() throws Exception {
        Stage stage = new Stage();
        Button addButton = new Button("Add Course");
        Button deleteButton = new Button("Delete Course");
        Button refreshButton = new Button("Refresh");
        Button exitButton = new Button("Exit");
        VBox leftBox = new VBox(10);
        leftBox.getChildren().addAll(new Label("My Registered Courses"), myCoursesList, deleteButton);
        VBox rightBox = new VBox(10);
        rightBox.getChildren().addAll(new Label("Available Courses"), availableCoursesList, addButton);
        HBox courseBox = new HBox(15, leftBox, rightBox);
        HBox.setHgrow(leftBox, Priority.ALWAYS);
        HBox.setHgrow(rightBox, Priority.ALWAYS);
        VBox.setVgrow(myCoursesList, Priority.ALWAYS);
        VBox.setVgrow(availableCoursesList, Priority.ALWAYS);
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(new Label("Course Registration"), new Label("Student ID: " + studentId), courseBox, refreshButton, exitButton);
        VBox.setVgrow(courseBox, Priority.ALWAYS);

        addButton.setOnAction(e -> {
            Course selected = availableCoursesList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                try { db.addCourse(studentId, selected.getCourseID()); loadCourses(); }
                catch (Exception ex) { showAlert("Add Error", ex.getMessage()); }
            }
        });
        deleteButton.setOnAction(e -> {
            Course selected = myCoursesList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                try { db.deleteCourse(studentId, selected.getCourseID()); loadCourses(); }
                catch (Exception ex) { showAlert("Delete Error", ex.getMessage()); }
            }
        });
        refreshButton.setOnAction(e -> {
            try { loadCourses(); }
            catch (Exception ex) { showAlert("Refresh Error", ex.getMessage()); }
        });
        exitButton.setOnAction(e -> stage.close());
        loadCourses();
        stage.setTitle("Course Enrollment Manager");
        stage.setScene(new Scene(root, 700, 500));
        stage.show();
    }

    private void loadCourses() throws Exception {
        myCoursesList.setItems(db.getMyCourses(studentId));
        availableCoursesList.setItems(db.getAvailableCourses(studentId));
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
