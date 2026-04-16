package org.example.ug9;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class KalkulatorController {


    String proses;

    // TODO:
    // Deklarasikan semua komponen sesuai FXML
    @FXML
    TextField txt;
    @FXML
    Button btn1;
    @FXML
    Button btn2;
    @FXML
    Button btn3;
    @FXML
    Button btn4;
    @FXML
    Button btn5;
    @FXML
    Button btn6;
    @FXML
    Button btn7;
    @FXML
    Button btn8;
    @FXML
    Button btn9;
    @FXML
    Button btn0;
    @FXML
    Button btnKali;
    @FXML
    Button btnMinus;
    @FXML
    Button btnPlus;
    @FXML
    Button btnSama;
    @FXML
    Button btnTitik;
    @FXML
    Button btnBagi;
    @FXML
    Button btnClear;

    @FXML
    void proses(ActionEvent event) {
        // TODO:
        // Method ini dipanggil saat tombol angka/operator ditekan

        // 1. Ambil tombol yang diklik
        // Hint:
        // Button tombol = (Button) event.getSource();
        Button tombol = (Button) event.getSource();
        // 2. Ambil teks dari tombol
        // Hint:
        // String value = tombol.getText();
        String value = tombol.getText();
        // 3. Tambahkan ke TextField (append)
        // Hint:
        // txt.setText(txt.getText() + value);
        txt.setText(txt.getText() + value);

    }

    @FXML
    void btnHapus(ActionEvent event) {
        // TODO:
        // Method untuk tombol Clear

        // 1. Kosongkan TextField
        txt.clear();
        // Hint:
        // txt.clear();
    }

    @FXML
    void btnEquals(ActionEvent event) {
        // TODO:
        // Method untuk menghitung hasil

        // 1. Ambil ekspresi dari TextField
        // Hint:
        // String operasi = txt.getText();
        String operasi = txt.getText();
        // 2. Hitung hasil menggunakan InfixCalculator
        // Hint:
        // double hasil = InfixCalculator.evaluate(operasi);
        double hasil = InfixCalculator.evaluate(operasi);
        // 3. Tampilkan hasil ke TextField
        // Hint:
        // txt.setText(String.valueOf(hasil));
        txt.setText(String.valueOf(hasil));
    }
}