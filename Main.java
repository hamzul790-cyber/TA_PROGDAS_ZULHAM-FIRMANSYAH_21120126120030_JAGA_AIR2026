// JAGA AIR -Zulham Firmansyah -21120126120030 - Push Via CLI
package org.example;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

// CLASS INDUK (INHERITANCE)
abstract class DataAir {

    // VARIABEL DAN TIPE DATA
    protected double kapasitasAir;
    protected double penggunaanAir;

    // CONSTRUCTOR
    public DataAir(double kapasitasAir) {
        this.kapasitasAir = kapasitasAir;
        this.penggunaanAir = 0;
    }

    // METHOD ABSTRAK
    public abstract String getStatusAir();
}

// CLASS TURUNAN
class PengelolaanAir extends DataAir {

    // ARRAY UNTUK RIWAYAT
    private String[] riwayat = new String[100];
    private int jumlahRiwayat;

    // CONSTRUCTOR
    public PengelolaanAir(double kapasitasAir) {
        super(kapasitasAir);
        jumlahRiwayat = 0;
    }

    // METHOD MENAMBAHKAN PENGGUNAAN AIR
    public boolean tambahPenggunaan(double jumlah) {

        // PENGKONDISIAN
        if (jumlah <= 0) {
            return false;
        } else if (penggunaanAir + jumlah > kapasitasAir) {
            return false;
        } else if (jumlahRiwayat >= riwayat.length) {
            return false;
        } else {
            penggunaanAir += jumlah;

            riwayat[jumlahRiwayat] =
                    "Penggunaan air: " + jumlah + " Liter";

            jumlahRiwayat++;

            return true;
        }
    }

    // METHOD MENGHITUNG SISA AIR
    public double hitungSisaAir() {
        return kapasitasAir - penggunaanAir;
    }

    // METHOD MENGHITUNG PERSENTASE
    public double hitungPersentase() {
        return penggunaanAir / kapasitasAir;
    }

    // METHOD STATUS AIR
    @Override
    public String getStatusAir() {

        double sisaAir = hitungSisaAir();

        if (sisaAir <= 200) {
            return "Air Hampir Habis!";
        } else if (sisaAir <= 500) {
            return "Persediaan Air Menipis";
        } else {
            return "Air Masih Mencukupi";
        }
    }

    // METHOD MENGAMBIL RIWAYAT
    public String[] getRiwayat() {
        String[] hasil = new String[jumlahRiwayat];

        // PERULANGAN FOR
        for (int i = 0; i < jumlahRiwayat; i++) {
            hasil[i] = riwayat[i];
        }

        return hasil;
    }

    // METHOD MENGAMBIL KAPASITAS
    public double getKapasitasAir() {
        return kapasitasAir;
    }

    // METHOD MENGAMBIL PENGGUNAAN
    public double getPenggunaanAir() {
        return penggunaanAir;
    }
}

// CLASS UTAMA JAVAFX
public class Main extends Application {

    // OBJECT
    private PengelolaanAir air = new PengelolaanAir(1000);

    // VARIABEL LABEL
    private Label kapasitasLabel;
    private Label penggunaanLabel;
    private Label sisaLabel;
    private Label statusLabel;

    private ProgressBar progressBar;
    private TextArea riwayatArea;

    @Override
    public void start(Stage stage) {

        // JUDUL APLIKASI
        Label judul = new Label("JAGA AIR");

        judul.setFont(Font.font("Arial", 28));
        judul.setTextFill(Color.WHITE);

        Label subjudul = new Label(
                "Sistem Monitoring Penggunaan Air"
        );

        subjudul.setTextFill(Color.WHITE);

        VBox header = new VBox(8, judul, subjudul);

        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(25));
        header.setStyle(
                "-fx-background-color: #087E8B;"
        );

        // INFORMASI AIR
        Label kapasitasTitle = new Label("Kapasitas Air");
        kapasitasLabel = new Label("1000 Liter");

        Label penggunaanTitle = new Label("Penggunaan Air");
        penggunaanLabel = new Label("0 Liter");

        Label sisaTitle = new Label("Sisa Air");
        sisaLabel = new Label("1000 Liter");

        VBox card1 = buatCard(kapasitasTitle, kapasitasLabel);
        VBox card2 = buatCard(penggunaanTitle, penggunaanLabel);
        VBox card3 = buatCard(sisaTitle, sisaLabel);

        HBox informasi = new HBox(15, card1, card2, card3);

        informasi.setAlignment(Pos.CENTER);

        // MONITORING AIR
        Label monitoringTitle = new Label("Monitoring Air");

        monitoringTitle.setFont(Font.font("Arial", 18));

        progressBar = new ProgressBar(0);
        progressBar.setMaxWidth(Double.MAX_VALUE);

        statusLabel = new Label("Air Masih Mencukupi");
        statusLabel.setTextFill(Color.GREEN);

        VBox monitoring = new VBox(
                15,
                monitoringTitle,
                progressBar,
                statusLabel
        );

        monitoring.setPadding(new Insets(20));
        monitoring.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 10;"
        );

        // INPUT PENGGUNAAN AIR
        Label inputTitle = new Label(
                "Tambah Penggunaan Air"
        );

        inputTitle.setFont(Font.font("Arial", 18));

        TextField inputAir = new TextField();

        inputAir.setPromptText(
                "Masukkan jumlah air (Liter)"
        );

        Button tambahButton = new Button(
                "Tambah Penggunaan"
        );

        tambahButton.setMaxWidth(Double.MAX_VALUE);

        tambahButton.setStyle(
                "-fx-background-color: #087E8B;" +
                        "-fx-text-fill: white;"
        );

        // EVENT BUTTON
        tambahButton.setOnAction(e -> {

            try {

                // VARIABEL LOKAL
                double jumlah = Double.parseDouble(
                        inputAir.getText()
                );

                // MEMANGGIL METHOD
                boolean berhasil = air.tambahPenggunaan(jumlah);

                if (berhasil) {

                    perbaruiDashboard();

                    inputAir.clear();

                    tampilkanPesan(
                            "Penggunaan air berhasil ditambahkan!"
                    );

                } else {

                    tampilkanPesan(
                            "Jumlah air tidak valid atau melebihi kapasitas!"
                    );
                }

            } catch (NumberFormatException ex) {

                tampilkanPesan(
                        "Masukkan angka yang benar!"
                );
            }
        });

        VBox inputBox = new VBox(
                15,
                inputTitle,
                inputAir,
                tambahButton
        );

        inputBox.setPadding(new Insets(20));
        inputBox.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 10;"
        );

        // RIWAYAT PENGGUNAAN
        Label riwayatTitle = new Label(
                "Riwayat Penggunaan Air"
        );

        riwayatTitle.setFont(Font.font("Arial", 18));

        riwayatArea = new TextArea();

        riwayatArea.setEditable(false);
        riwayatArea.setPrefHeight(150);

        VBox riwayatBox = new VBox(
                15,
                riwayatTitle,
                riwayatArea
        );

        riwayatBox.setPadding(new Insets(20));
        riwayatBox.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 10;"
        );

        // LAYOUT UTAMA
        VBox root = new VBox(
                20,
                header,
                informasi,
                monitoring,
                inputBox,
                riwayatBox
        );

        root.setPadding(new Insets(20));
        root.setStyle(
                "-fx-background-color: #EAF4F4;"
        );

        ScrollPane scrollPane = new ScrollPane(root);

        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 750, 750);

        stage.setTitle("JAGA AIR");
        stage.setScene(scene);
        stage.setMinWidth(600);
        stage.setMinHeight(650);
        stage.show();

        // MEMPERBARUI TAMPILAN AWAL
        perbaruiDashboard();
    }

    // METHOD MEMBUAT CARD
    private VBox buatCard(Label judul, Label nilai) {

        judul.setFont(Font.font("Arial", 14));

        nilai.setFont(Font.font("Arial", 22));
        nilai.setTextFill(Color.web("#087E8B"));

        VBox card = new VBox(12, judul, nilai);

        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setPrefWidth(210);

        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 10;"
        );

        return card;
    }

    // METHOD MEMPERBARUI DASHBOARD
    private void perbaruiDashboard() {

        kapasitasLabel.setText(
                air.getKapasitasAir() + " Liter"
        );

        penggunaanLabel.setText(
                air.getPenggunaanAir() + " Liter"
        );

        sisaLabel.setText(
                air.hitungSisaAir() + " Liter"
        );

        progressBar.setProgress(
                air.hitungPersentase()
        );

        // PENGKONDISIAN STATUS
        String status = air.getStatusAir();

        statusLabel.setText("Status: " + status);

        if (air.hitungSisaAir() <= 200) {
            statusLabel.setTextFill(Color.RED);
        } else if (air.hitungSisaAir() <= 500) {
            statusLabel.setTextFill(Color.ORANGE);
        } else {
            statusLabel.setTextFill(Color.GREEN);
        }

        // PERULANGAN UNTUK MENAMPILKAN ARRAY
        riwayatArea.clear();

        String[] dataRiwayat = air.getRiwayat();

        for (int i = 0; i < dataRiwayat.length; i++) {

            riwayatArea.appendText(
                    (i + 1) + ". " + dataRiwayat[i] + "\n"
            );
        }
    }

    // METHOD MENAMPILKAN PESAN
    private void tampilkanPesan(String pesan) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    // METHOD MAIN
    public static void main(String[] args) {
        launch(args);
    }
}
