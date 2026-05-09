/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controllers;

import DAO.EnrollmentDAO;
import Models.Enrollment;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 *
 * @author hp
 */
public class EnrollmentController {

    @FXML
    private TextField txtStudentId;
    @FXML
    private TextField txtCourseId;
    @FXML
    private DatePicker dpDate;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnUpdate;
    @FXML
    private Button btnDelete;
    @FXML
    private TableView<Enrollment> tblEnrollments;
    @FXML
    private TableColumn<Enrollment, Integer> colStudentId;
    @FXML
    private TableColumn<Enrollment, String> colCourseId;
    @FXML
    private TableColumn<Enrollment, String> colDate;

    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    public void initialize() {
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colCourseId.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("enrollmentDate"));

        loadData(); // تحميل البيانات في الجدول  
    }

    private void loadData() {
        ObservableList<Enrollment> list = FXCollections.observableArrayList(enrollmentDAO.showAllRecords());
        tblEnrollments.setItems(list);
    }

    @FXML
    private void handleAdd(ActionEvent event) {
        try {
            int sId = Integer.parseInt(txtStudentId.getText());
            String cId = txtCourseId.getText();
            String date = dpDate.getValue().format(DateTimeFormatter.ISO_DATE);

            Enrollment enrollment = new Enrollment(sId, cId, date);
            enrollmentDAO.addNewRecord(enrollment); 

            loadData(); // تحديث الجدول
            clearFields();
            showAlert("Success", "Enrollment added successfully!");
        } catch (Exception e) {
            showAlert("Error", "Check inputs or duplicate enrollment: " + e.getMessage());
        }
    }

    @FXML
    private void handleUpdate(ActionEvent event) {
        try {
            int sId = Integer.parseInt(txtStudentId.getText());
            String cId = txtCourseId.getText();
            String date = dpDate.getValue().format(DateTimeFormatter.ISO_DATE);

            enrollmentDAO.updateRecord(new Enrollment(sId, cId, date));
            loadData();
            showMsg("Updated Successfully!");
        } catch (Exception e) {
            showMsg("Error: " + e.getMessage());
        }
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        Enrollment selected = tblEnrollments.getSelectionModel().getSelectedItem();
        if (selected != null) {
            enrollmentDAO.deleteRecord(selected.getStudentId(), selected.getCourseId());
            loadData();
            showAlert("Success", "Enrollment deleted!");
        } else {
            showAlert("Warning", "Please select an item from the table");
        }
    }

    private void clearFields() {
        txtStudentId.clear();
        txtCourseId.clear();
        dpDate.setValue(null);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void showMsg(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).showAndWait();
    }

}
