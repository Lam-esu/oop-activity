package com.secureapp.controller;

import com.secureapp.dao.RecordDAO;
import com.secureapp.model.Record;
import com.secureapp.service.Session;
import com.secureapp.util.AlertUtil;
import com.secureapp.util.SceneManager;
import com.secureapp.util.ValidationUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RecordsController {
    @FXML private TableView<Record> recordsTable;
    @FXML private TableColumn<Record, Integer> idColumn;
    @FXML private TableColumn<Record, String> titleColumn;
    @FXML private TableColumn<Record, String> descriptionColumn;
    @FXML private TableColumn<Record, String> categoryColumn;

    @FXML private TextField titleField;
    @FXML private TextArea descriptionArea;
    @FXML private TextField categoryField;

    private final RecordDAO recordDAO = new RecordDAO();

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getId()).asObject());
        titleColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getTitle()));
        descriptionColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getDescription()));
        categoryColumn.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getCategory()));

        recordsTable.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, selected) -> {
            if (selected != null) {
                titleField.setText(selected.getTitle());
                descriptionArea.setText(selected.getDescription());
                categoryField.setText(selected.getCategory());
            }
        });

        loadRecords();
    }

    private void loadRecords() {
        try {
            recordsTable.setItems(FXCollections.observableArrayList(recordDAO.findAll()));
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.error("Unable to load records.");
        }
    }

    @FXML
    private void createRecord() {
        String title = titleField.getText();
        String description = descriptionArea.getText();
        String category = categoryField.getText();

        if (!ValidationUtil.isValidRecordInput(title, description, category)) {
            AlertUtil.warning("Please provide valid title, description, and category.");
            return;
        }

        try {
            Record record = new Record(
                    title.trim(),
                    description.trim(),
                    category.trim(),
                    Session.getCurrentUser().getId()
            );

            recordDAO.create(record);
            clearForm();
            loadRecords();
            AlertUtil.info("Record created successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.error("Unable to create record.");
        }
    }

    @FXML
    private void updateRecord() {
        Record selected = recordsTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            AlertUtil.warning("Please select a record to update.");
            return;
        }

        String title = titleField.getText();
        String description = descriptionArea.getText();
        String category = categoryField.getText();

        if (!ValidationUtil.isValidRecordInput(title, description, category)) {
            AlertUtil.warning("Please provide valid title, description, and category.");
            return;
        }

        try {
            selected.setTitle(title.trim());
            selected.setDescription(description.trim());
            selected.setCategory(category.trim());

            recordDAO.update(selected);
            clearForm();
            loadRecords();
            AlertUtil.info("Record updated successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.error("Unable to update record.");
        }
    }

    @FXML
    private void deleteRecord() {
        Record selected = recordsTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            AlertUtil.warning("Please select a record to delete.");
            return;
        }

        try {
            recordDAO.delete(selected.getId());
            clearForm();
            loadRecords();
            AlertUtil.info("Record deleted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.error("Unable to delete record.");
        }
    }

    @FXML
    private void clearForm() {
        recordsTable.getSelectionModel().clearSelection();
        titleField.clear();
        descriptionArea.clear();
        categoryField.clear();
    }

    @FXML
    private void backToDashboard() {
        SceneManager.switchScene("/com/secureapp/view/dashboard.fxml", "Secure Records - Dashboard");
    }
}
