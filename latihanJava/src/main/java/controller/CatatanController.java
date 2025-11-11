package controller;

import Model.Catatan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

public class CatatanController {

    // Komponen UI dari FXML
    @FXML private TextField txtJudul;
    @FXML private DatePicker dateTanggal;
    @FXML private TextArea txtIsi;
    @FXML private ComboBox<String> comboKategori;
    @FXML private TableView<Catatan> tableCatatan;
    @FXML private TableColumn<Catatan, String> colJudul;
    @FXML private TableColumn<Catatan, LocalDate> colTanggal;
    @FXML private TableColumn<Catatan, String> colKategori;
    @FXML private TableColumn<Catatan, String> colIsi;

    private ObservableList<Catatan> dataCatatan = FXCollections.observableArrayList();
    private Catatan selectedCatatan = null;

    @FXML
    public void initialize() {
        comboKategori.setItems(FXCollections.observableArrayList(
                "Pribadi", "Pekerjaan", "Tugas", "Ide", "Lainnya"
        ));

        colJudul.setCellValueFactory(new PropertyValueFactory<>("judul"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colKategori.setCellValueFactory(new PropertyValueFactory<>("kategori"));
        colIsi.setCellValueFactory(new PropertyValueFactory<>("isi"));

        tableCatatan.setItems(dataCatatan);

        tableCatatan.setOnMouseClicked(event -> {
            if (tableCatatan.getSelectionModel().getSelectedItem() != null) {
                selectedCatatan = tableCatatan.getSelectionModel().getSelectedItem();
                tampilkanDataKeForm(selectedCatatan);
            }
        });
    }

    @FXML
    public void tambahCatatan() {
        if (txtJudul.getText().isEmpty() || txtIsi.getText().isEmpty() ||
                comboKategori.getValue() == null || dateTanggal.getValue() == null) {
            showAlert("Error", "Harap isi semua data!", Alert.AlertType.ERROR);
            return;
        }

        Catatan catatanBaru = new Catatan(
                txtJudul.getText(),
                txtIsi.getText(),
                comboKategori.getValue(),
                dateTanggal.getValue()
        );

        dataCatatan.add(catatanBaru);
        resetForm();
        showAlert("Sukses", "Catatan berhasil ditambahkan!", Alert.AlertType.INFORMATION);
    }

    @FXML
    public void editCatatan() {
        if (selectedCatatan == null) {
            showAlert("Peringatan", "Pilih catatan yang ingin diedit!", Alert.AlertType.WARNING);
            return;
        }

        selectedCatatan.setJudul(txtJudul.getText());
        selectedCatatan.setIsi(txtIsi.getText());
        selectedCatatan.setKategori(comboKategori.getValue());
        selectedCatatan.setTanggal(dateTanggal.getValue());

        tableCatatan.refresh();
        resetForm();
        showAlert("Sukses", "Catatan berhasil diperbarui!", Alert.AlertType.INFORMATION);
    }

    @FXML
    public void hapusCatatan() {
        Catatan selected = tableCatatan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Peringatan", "Pilih catatan yang ingin dihapus!", Alert.AlertType.WARNING);
            return;
        }

        dataCatatan.remove(selected);
        resetForm();
        showAlert("Sukses", "Catatan berhasil dihapus!", Alert.AlertType.INFORMATION);
    }

    @FXML
    public void resetForm() {
        txtJudul.clear();
        txtIsi.clear();
        comboKategori.setValue(null);
        dateTanggal.setValue(null);
        selectedCatatan = null;
        tableCatatan.getSelectionModel().clearSelection();
    }

    private void tampilkanDataKeForm(Catatan catatan) {
        txtJudul.setText(catatan.getJudul());
        txtIsi.setText(catatan.getIsi());
        comboKategori.setValue(catatan.getKategori());
        dateTanggal.setValue(catatan.getTanggal());
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
