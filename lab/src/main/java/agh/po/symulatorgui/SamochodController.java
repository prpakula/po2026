package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {

    @FXML private TextField modelTextField;
    @FXML private TextField nrRejestracyjnyTextField;
    @FXML private TextField wagaTextField;
    @FXML private TextField predkoscTextField;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;

    @FXML private TextField skrzyniaNazwaTextField;
    @FXML private TextField skrzyniaCenaTextField;
    @FXML private TextField skrzyniaWagaTextField;
    @FXML private TextField biegTextField;
    @FXML private Button zwiekszBiegButton;
    @FXML private Button zmniejszBiegButton;

    @FXML private TextField silnikNazwaTextField;
    @FXML private TextField silnikCenaTextField;
    @FXML private TextField silnikWagaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button dodajGazuButton;
    @FXML private Button ujmijGazuButton;

    @FXML private TextField sprzegloNazwaTextField;
    @FXML private TextField sprzegloCenaTextField;
    @FXML private TextField sprzegloWagaTextField;
    @FXML private TextField sprzegloStanTextField;
    @FXML private Button wcisnijSprzegloButton;
    @FXML private Button zwolnijSprzegloButton;

    @FXML private ComboBox<Samochód> carComboBox;
    @FXML private Button dodajNowyButton;
    @FXML private Button usunButton;
    @FXML private Pane mapaPane;
    @FXML private ImageView carImageView;

    private ObservableList<Samochód> samochody = FXCollections.observableArrayList();
    private Samochód samochod;
    private Image focusImage;
    private Image t50Image;

    @FXML
    public void initialize() {
        focusImage = new Image(getClass().getResource("/images/car.jpg").toExternalForm());
        t50Image = new Image(getClass().getResource("/images/T50.png").toExternalForm());

        // Auto 1: Ford Focus RS
        Sprzęgło sprzeglo1 = new Sprzęgło("Sportowe", 12.0, 1500.0);
        SkrzyniaBiegów skrzynia1 = new SkrzyniaBiegów("Manualna 6b", 45.0, 4500.0, 6, sprzeglo1);
        Silnik silnik1 = new Silnik("2.3 EcoBoost", 160.0, 12000.0, 6800);
        samochody.add(new Samochód("RZ 9379G", "Ford Focus RS", silnik1, skrzynia1, new Pozycja(0, 0)));

        // Auto 2: GMA T50
        Sprzęgło sprzeglo2 = new Sprzęgło("3-tarczowe", 5.0, 45000.0);
        SkrzyniaBiegów skrzynia2 = new SkrzyniaBiegów("Manualna 6b Xtrac", 80.5, 350000.0, 6, sprzeglo2);
        Silnik silnik2 = new Silnik("3.9 V12 Cosworth GMA", 178.0, 1500000.0, 12100);
        samochody.add(new Samochód("123456", "GMA T50", silnik2, skrzynia2, new Pozycja(50, 50)));

        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        refresh();
    }

    private void refresh() {
        if (samochod == null) {
            modelTextField.clear();
            nrRejestracyjnyTextField.clear();
            wagaTextField.clear();
            predkoscTextField.clear();
            skrzyniaNazwaTextField.clear();
            skrzyniaCenaTextField.clear();
            skrzyniaWagaTextField.clear();
            biegTextField.clear();
            silnikNazwaTextField.clear();
            silnikCenaTextField.clear();
            silnikWagaTextField.clear();
            obrotyTextField.clear();
            sprzegloNazwaTextField.clear();
            sprzegloCenaTextField.clear();
            sprzegloWagaTextField.clear();
            sprzegloStanTextField.clear();
            carImageView.setImage(null);
            return;
        }

        // Samochód
        modelTextField.setText(samochod.getModel());
        nrRejestracyjnyTextField.setText(samochod.getNrRejest());
        wagaTextField.setText(String.valueOf(samochod.getWaga()));
        predkoscTextField.setText(String.valueOf(samochod.getAktPredkosc()));

        // Skrzynia biegów
        SkrzyniaBiegów skrzynia = samochod.getSkrzynia();
        skrzyniaNazwaTextField.setText(skrzynia.getNazwa());
        skrzyniaCenaTextField.setText(String.valueOf(skrzynia.getCena()));
        skrzyniaWagaTextField.setText(String.valueOf(skrzynia.getWaga()));
        biegTextField.setText(String.valueOf(skrzynia.getAktBieg()));

        // Silnik
        Silnik silnik = samochod.getSilnik();
        silnikNazwaTextField.setText(silnik.getNazwa());
        silnikCenaTextField.setText(String.valueOf(silnik.getCena()));
        silnikWagaTextField.setText(String.valueOf(silnik.getWaga()));
        obrotyTextField.setText(String.valueOf(silnik.getObroty()));

        // Sprzęgło
        Sprzęgło sprzeglo = skrzynia.getSprzeglo();
        sprzegloNazwaTextField.setText(sprzeglo.getNazwa());
        sprzegloCenaTextField.setText(String.valueOf(sprzeglo.getCena()));
        sprzegloWagaTextField.setText(String.valueOf(sprzeglo.getWaga()));
        sprzegloStanTextField.setText(sprzeglo.getStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        // Ikona i położenie samochodu na mapie
        if (samochod.getModel().contains("T50")) {
            carImageView.setImage(t50Image);
        } else {
            carImageView.setImage(focusImage);
        }
        carImageView.setTranslateX(samochod.getAktualnaPozycja().getX());
        carImageView.setTranslateY(samochod.getAktualnaPozycja().getY());
    }

    @FXML
    private void onWlaczButton() {
        if (samochod == null) return;
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onWylaczButton() {
        if (samochod == null) return;
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onZwiekszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onZmniejszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onDodajGazuButton() {
        if (samochod == null) return;
        samochod.getSilnik().zwiekszObroty();
        refresh();
    }

    @FXML
    private void onUjmijGazuButton() {
        if (samochod == null) return;
        samochod.getSilnik().zmniejszObroty();
        refresh();
    }

    @FXML
    private void onWcisnijSprzegloButton() {
        if (samochod == null) return;
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onZwolnijSprzegloButton() {
        if (samochod == null) return;
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    @FXML
    private void onUsunButton() {
        if (samochod != null) {
            samochody.remove(samochod);
            if (!samochody.isEmpty()) {
                carComboBox.getSelectionModel().selectFirst();
                samochod = carComboBox.getSelectionModel().getSelectedItem();
            } else {
                samochod = null;
            }
            refresh();
        }
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}