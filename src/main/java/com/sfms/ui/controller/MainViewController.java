package main.java.com.sfms.ui.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.HBox;
import javafx.util.Duration;
import main.java.com.sfms.domain.Machine;
import main.java.com.sfms.domain.Sensor;
import main.java.com.sfms.domain.AlertLog;
import main.java.com.sfms.domain.QualityInspection;
import main.java.com.sfms.domain.EnergyConsumptionRecord;
import main.java.com.sfms.service.MachineService;
import main.java.com.sfms.service.SensorService;
import main.java.com.sfms.service.AlertService;
import main.java.com.sfms.service.QualityService;
import main.java.com.sfms.service.EnergyService;
import main.java.com.sfms.service.DashboardService;

import java.time.LocalDate;
import java.util.Optional;

public class MainViewController {

    @FXML
    private BorderPane rootPane;

    @FXML
    private TabPane mainTabPane;

    @FXML
    private Tab dashboardTab;

    @FXML
    private Tab machinesTab;

    @FXML
    private Tab sensorsTab;

    @FXML
    private Tab qualityTab;

    @FXML
    private Tab energyTab;

    @FXML
    private Tab alertsTab;

    // -------- DASHBOARD CONTROLS --------

    @FXML
    private Label lblTotalMachines;

    @FXML
    private Label lblActiveSensors;

    @FXML
    private Label lblCriticalAlerts24h;

    @FXML
    private Label lblEnergyLast24h;

    @FXML
    private Button btnRefreshDashboard;

    private final DashboardService dashboardService = new DashboardService();

    // -------- MACHINES TAB --------

    @FXML
    private BorderPane machinesPane;

    @FXML
    private TableView<Machine> machinesTable;

    @FXML
    private TableColumn<Machine, String> colCode;

    @FXML
    private TableColumn<Machine, String> colName;

    @FXML
    private TableColumn<Machine, String> colLine;

    @FXML
    private TableColumn<Machine, String> colStatus;

    @FXML
    private TableColumn<Machine, String> colInstalledAt;

    @FXML
    private TableColumn<Machine, String> colManufacturer;

    @FXML
    private TableColumn<Machine, String> colModel;

    @FXML
    private Button btnRefreshMachines;

    // ✨ ΝΕΑ ΚΟΥΜΠΙΑ CRUD ΣΤΟ MACHINES TAB
    @FXML
    private Button btnAddMachine;

    @FXML
    private Button btnEditMachine;

    @FXML
    private Button btnDeleteMachine;

    private final MachineService machineService = new MachineService();
    private final ObservableList<Machine> machinesData = FXCollections.observableArrayList();

    // -------- SENSORS TAB --------

    @FXML
    private BorderPane sensorsPane;

    @FXML
    private TableView<Sensor> sensorsTable;

    @FXML
    private TableColumn<Sensor, Integer> colSensorId;

    @FXML
    private TableColumn<Sensor, Integer> colSensorMachineId;

    @FXML
    private TableColumn<Sensor, String> colSensorType;

    @FXML
    private TableColumn<Sensor, String> colSensorUnit;

    @FXML
    private TableColumn<Sensor, Number> colSensorMin;

    @FXML
    private TableColumn<Sensor, Number> colSensorMax;

    @FXML
    private TableColumn<Sensor, Boolean> colSensorActive;

    @FXML
    private TableColumn<Sensor, String> colSensorDescription;

    @FXML
    private Button btnRefreshSensors;

    private final SensorService sensorService = new SensorService();
    private final ObservableList<Sensor> sensorsData = FXCollections.observableArrayList();

    // -------- QUALITY TAB --------

    @FXML
    private BorderPane qualityPane;

    @FXML
    private TableView<QualityInspection> qualityTable;

    @FXML
    private TableColumn<QualityInspection, Integer> colInspectionId;

    @FXML
    private TableColumn<QualityInspection, String> colBatchCode;

    @FXML
    private TableColumn<QualityInspection, String> colQualityLine;

    @FXML
    private TableColumn<QualityInspection, String> colInspectedAt;

    @FXML
    private TableColumn<QualityInspection, Integer> colAccepted;

    @FXML
    private TableColumn<QualityInspection, Integer> colRejected;

    @FXML
    private TableColumn<QualityInspection, String> colInspector;

    @FXML
    private TableColumn<QualityInspection, String> colRemarks;

    @FXML
    private Button btnRefreshQuality;

    private final QualityService qualityService = new QualityService();
    private final ObservableList<QualityInspection> qualityData = FXCollections.observableArrayList();

    // -------- ENERGY TAB --------

    @FXML
    private BorderPane energyPane;

    @FXML
    private TableView<EnergyConsumptionRecord> energyTable;

    @FXML
    private TableColumn<EnergyConsumptionRecord, Integer> colEnergyId;

    @FXML
    private TableColumn<EnergyConsumptionRecord, Integer> colEnergyMachineId;

    @FXML
    private TableColumn<EnergyConsumptionRecord, String> colEnergyStart;

    @FXML
    private TableColumn<EnergyConsumptionRecord, String> colEnergyEnd;

    @FXML
    private TableColumn<EnergyConsumptionRecord, Number> colEnergyKwh;

    @FXML
    private TableColumn<EnergyConsumptionRecord, Number> colEnergyCost;

    @FXML
    private Button btnRefreshEnergy;

    private final EnergyService energyService = new EnergyService();
    private final ObservableList<EnergyConsumptionRecord> energyData = FXCollections.observableArrayList();

    // -------- ALERTS TAB --------

    @FXML
    private BorderPane alertsPane;

    @FXML
    private TableView<AlertLog> alertsTable;

    @FXML
    private TableColumn<AlertLog, Integer> colAlertId;

    @FXML
    private TableColumn<AlertLog, String> colAlertSource;

    @FXML
    private TableColumn<AlertLog, Integer> colAlertRefId;

    @FXML
    private TableColumn<AlertLog, String> colAlertLevel;

    @FXML
    private TableColumn<AlertLog, String> colAlertMessage;

    @FXML
    private TableColumn<AlertLog, String> colAlertCreatedAt;

    @FXML
    private Button btnRefreshAlerts;

    private final AlertService alertService = new AlertService();
    private final ObservableList<AlertLog> alertsData = FXCollections.observableArrayList();

    private Timeline alertsTimeline;

    // --------------------------------

    @FXML
    public void initialize() {
        // Dashboard
        setupDashboardActions();
        loadDashboardKPIs();

        // Machines
        setupMachinesTable();
        setupMachinesActions();
        loadMachines();

        // Sensors
        setupSensorsTable();
        setupSensorsActions();
        loadSensors();

        // Quality
        setupQualityTable();
        setupQualityActions();
        loadQualityInspections();

        // Energy
        setupEnergyTable();
        setupEnergyActions();
        loadEnergyRecords();

        // Alerts
        setupAlertsTable();
        setupAlertsActions();
        loadAlerts();
        startAlertsAutoRefresh();
    }

    private StackPane centeredLabel(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("placeholder-label");

        StackPane pane = new StackPane(label);
        pane.getStyleClass().add("placeholder-pane");
        return pane;
    }

    // ---------- DASHBOARD LOGIC ----------

    private void setupDashboardActions() {
        if (btnRefreshDashboard != null) {
            btnRefreshDashboard.setOnAction(e -> loadDashboardKPIs());
        }
    }

    private void loadDashboardKPIs() {
        try {
            int totalMachines = dashboardService.getTotalMachines();
            int activeSensors = dashboardService.getActiveSensors();
            int criticalAlerts = dashboardService.getCriticalAlertsLast24h();
            double energyLast24h = dashboardService.getEnergyLast24h();

            if (lblTotalMachines != null) {
                lblTotalMachines.setText(String.valueOf(totalMachines));
            }
            if (lblActiveSensors != null) {
                lblActiveSensors.setText(String.valueOf(activeSensors));
            }
            if (lblCriticalAlerts24h != null) {
                lblCriticalAlerts24h.setText(String.valueOf(criticalAlerts));
            }
            if (lblEnergyLast24h != null) {
                lblEnergyLast24h.setText(String.format("%.2f", energyLast24h));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- MACHINES LOGIC ----------

    private void setupMachinesTable() {
        if (machinesTable == null) {
            System.err.println("machinesTable is null – check fx:id in FXML for machinesTable");
            return;
            }

        colCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colLine.setCellValueFactory(new PropertyValueFactory<>("line"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colInstalledAt.setCellValueFactory(new PropertyValueFactory<>("installedAt"));
        colManufacturer.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("model"));

        machinesTable.setItems(machinesData);
    }

    private void setupMachinesActions() {
        if (btnRefreshMachines != null) {
            btnRefreshMachines.setOnAction(e -> loadMachines());
        }

        // ✨ ΝΕΟ CRUD HOOKS
        if (btnAddMachine != null) {
            btnAddMachine.setOnAction(e -> onAddMachine());
        }
        if (btnEditMachine != null) {
            btnEditMachine.setOnAction(e -> onEditMachine());
        }
        if (btnDeleteMachine != null) {
            btnDeleteMachine.setOnAction(e -> onDeleteMachine());
        }
    }

    private void loadMachines() {
        machinesData.clear();
        try {
            machinesData.addAll(machineService.getAllMachines());
        } catch (Exception e) {
            e.printStackTrace();
            showError("Error loading machines", e.getMessage());
        }
    }

    // ---------- SENSORS LOGIC ----------

    private void setupSensorsTable() {
        if (sensorsTable == null) {
            System.err.println("sensorsTable is null – check fx:id in FXML for sensorsTable");
            return;
        }

        colSensorId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colSensorMachineId.setCellValueFactory(new PropertyValueFactory<>("machineId"));
        colSensorType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colSensorUnit.setCellValueFactory(new PropertyValueFactory<>("unit"));
        colSensorMin.setCellValueFactory(new PropertyValueFactory<>("minThreshold"));
        colSensorMax.setCellValueFactory(new PropertyValueFactory<>("maxThreshold"));
        colSensorActive.setCellValueFactory(new PropertyValueFactory<>("active"));
        colSensorDescription.setCellValueFactory(new PropertyValueFactory<>("description"));

        sensorsTable.setItems(sensorsData);
    }

    private void setupSensorsActions() {
        if (btnRefreshSensors != null) {
            btnRefreshSensors.setOnAction(e -> loadSensors());
        }
    }

    private void loadSensors() {
        sensorsData.clear();
        try {
            sensorsData.addAll(sensorService.getAllSensors());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- QUALITY LOGIC ----------

    private void setupQualityTable() {
        if (qualityTable == null) {
            System.err.println("qualityTable is null – check fx:id in FXML for qualityTable");
            return;
        }

        colInspectionId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colBatchCode.setCellValueFactory(new PropertyValueFactory<>("batchCode"));
        colQualityLine.setCellValueFactory(new PropertyValueFactory<>("line"));
        colInspectedAt.setCellValueFactory(new PropertyValueFactory<>("inspectedAt"));
        colAccepted.setCellValueFactory(new PropertyValueFactory<>("accepted"));
        colRejected.setCellValueFactory(new PropertyValueFactory<>("rejected"));
        colInspector.setCellValueFactory(new PropertyValueFactory<>("inspector"));
        colRemarks.setCellValueFactory(new PropertyValueFactory<>("remarks"));

        qualityTable.setItems(qualityData);
    }

    private void setupQualityActions() {
        if (btnRefreshQuality != null) {
            btnRefreshQuality.setOnAction(e -> loadQualityInspections());
        }
    }

    private void loadQualityInspections() {
        qualityData.clear();
        try {
            qualityData.addAll(qualityService.getAllInspections());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- ENERGY LOGIC ----------

    private void setupEnergyTable() {
        if (energyTable == null) {
            System.err.println("energyTable is null – check fx:id in FXML for energyTable");
            return;
        }

        colEnergyId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colEnergyMachineId.setCellValueFactory(new PropertyValueFactory<>("machineId"));
        colEnergyStart.setCellValueFactory(new PropertyValueFactory<>("periodStart"));
        colEnergyEnd.setCellValueFactory(new PropertyValueFactory<>("periodEnd"));
        colEnergyKwh.setCellValueFactory(new PropertyValueFactory<>("kwh"));
        colEnergyCost.setCellValueFactory(new PropertyValueFactory<>("cost"));

        energyTable.setItems(energyData);
    }

    private void setupEnergyActions() {
        if (btnRefreshEnergy != null) {
            btnRefreshEnergy.setOnAction(e -> loadEnergyRecords());
        }
    }

    private void loadEnergyRecords() {
        energyData.clear();
        try {
            energyData.addAll(energyService.getAllEnergyRecords());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- ALERTS LOGIC ----------

    private void setupAlertsTable() {
        if (alertsTable == null) {
            System.err.println("alertsTable is null – check fx:id in FXML for alertsTable");
            return;
        }

        colAlertId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colAlertSource.setCellValueFactory(new PropertyValueFactory<>("source"));
        colAlertRefId.setCellValueFactory(new PropertyValueFactory<>("refId"));
        colAlertLevel.setCellValueFactory(new PropertyValueFactory<>("level"));
        colAlertMessage.setCellValueFactory(new PropertyValueFactory<>("message"));
        colAlertCreatedAt.setCellValueFactory(new PropertyValueFactory<>("createdAt"));

        alertsTable.setItems(alertsData);

        alertsTable.setRowFactory(tableView -> new TableRow<AlertLog>() {
            @Override
            protected void updateItem(AlertLog item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setStyle("");
                    return;
                }

                String level = item.getLevel();
                if (level == null) {
                    setStyle("");
                    return;
                }

                switch (level.toLowerCase()) {
                    case "critical":
                        setStyle("-fx-background-color: #ffcccc;");
                        break;
                    case "warning":
                        setStyle("-fx-background-color: #fff4cc;");
                        break;
                    case "info":
                        setStyle("-fx-background-color: #e6ffed;");
                        break;
                    default:
                        setStyle("");
                }
            }
        });
    }

    private void setupAlertsActions() {
        if (btnRefreshAlerts != null) {
            btnRefreshAlerts.setOnAction(e -> loadAlerts());
        }
    }

    private void loadAlerts() {
        alertsData.clear();
        try {
            alertsData.addAll(alertService.getAllAlerts());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void startAlertsAutoRefresh() {
        if (alertsTimeline != null) {
            alertsTimeline.stop();
        }

        alertsTimeline = new Timeline(
                new KeyFrame(Duration.seconds(5), event -> loadAlerts())
        );
        alertsTimeline.setCycleCount(Timeline.INDEFINITE);
        alertsTimeline.play();
    }

    // ---------- MACHINES CRUD (NEW) ----------

    private void onAddMachine() {
        Machine toCreate = showMachineDialog(null);
        if (toCreate == null) {
            return; // cancelled
        }
        try {
            int newId = machineService.createMachine(toCreate);
            toCreate.setId(newId);
            loadMachines();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Error creating machine", e.getMessage());
        }
    }

    private void onEditMachine() {
        Machine selected = machinesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showInfo("No selection", "Please select a machine to edit.");
            return;
        }

        Machine updated = showMachineDialog(selected);
        if (updated == null) {
            return; // cancelled
        }

        try {
            machineService.updateMachine(updated);
            loadMachines();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Error updating machine", e.getMessage());
        }
    }

    private void onDeleteMachine() {
        Machine selected = machinesTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showInfo("No selection", "Please select a machine to delete.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Machine");
        confirm.setHeaderText("Delete machine " + selected.getCode() + "?");
        confirm.setContentText("This action cannot be undone.");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                machineService.deleteMachine(selected.getId());
                loadMachines();
            } catch (Exception e) {
                e.printStackTrace();
                showError("Error deleting machine", e.getMessage());
            }
        }
    }

    private Machine showMachineDialog(Machine existing) {
        boolean isEdit = (existing != null);

        Dialog<Machine> dialog = new Dialog<>();
        dialog.setTitle(isEdit ? "Edit Machine" : "Add Machine");
        dialog.setHeaderText(isEdit ? "Edit machine details" : "Create a new machine");

        ButtonType okButtonType = new ButtonType(isEdit ? "Save" : "Create", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(okButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField codeField = new TextField();
        TextField nameField = new TextField();
        TextField lineField = new TextField();
        TextField statusField = new TextField();
        TextField manufacturerField = new TextField();
        TextField modelField = new TextField();

        if (isEdit) {
            codeField.setText(existing.getCode());
            nameField.setText(existing.getName());
            lineField.setText(existing.getLine());
            statusField.setText(existing.getStatus());
            manufacturerField.setText(existing.getManufacturer());
            modelField.setText(existing.getModel());
        } else {
            statusField.setText("online");
        }

        grid.add(new Label("Code:"), 0, 0);
        grid.add(codeField, 1, 0);

        grid.add(new Label("Name:"), 0, 1);
        grid.add(nameField, 1, 1);

        grid.add(new Label("Line:"), 0, 2);
        grid.add(lineField, 1, 2);

        grid.add(new Label("Status:"), 0, 3);
        grid.add(statusField, 1, 3);

        grid.add(new Label("Manufacturer:"), 0, 4);
        grid.add(manufacturerField, 1, 4);

        grid.add(new Label("Model:"), 0, 5);
        grid.add(modelField, 1, 5);

        dialog.getDialogPane().setContent(grid);

        Node okButton = dialog.getDialogPane().lookupButton(okButtonType);
        okButton.setDisable(true);

        Runnable validate = () -> {
            boolean disabled = codeField.getText().trim().isEmpty()
                    || nameField.getText().trim().isEmpty()
                    || lineField.getText().trim().isEmpty();
            okButton.setDisable(disabled);
        };

        codeField.textProperty().addListener((obs, oldV, newV) -> validate.run());
        nameField.textProperty().addListener((obs, oldV, newV) -> validate.run());
        lineField.textProperty().addListener((obs, oldV, newV) -> validate.run());

        validate.run();

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == okButtonType) {
                if (isEdit) {
                    return new Machine(
                            existing.getId(),
                            codeField.getText().trim(),
                            nameField.getText().trim(),
                            lineField.getText().trim(),
                            statusField.getText().trim(),
                            existing.getInstalledAt(),
                            manufacturerField.getText().trim(),
                            modelField.getText().trim()
                    );
                } else {
                    return new Machine(
                            codeField.getText().trim(),
                            nameField.getText().trim(),
                            lineField.getText().trim(),
                            statusField.getText().trim(),
                            LocalDate.now(),
                            manufacturerField.getText().trim(),
                            modelField.getText().trim()
                    );
                }
            }
            return null;
        });

        Optional<Machine> result = dialog.showAndWait();
        return result.orElse(null);
    }

    // ---------- HELPER DIALOGS ----------

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}