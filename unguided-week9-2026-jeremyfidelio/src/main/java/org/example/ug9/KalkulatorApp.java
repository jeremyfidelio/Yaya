package org.example.ug9;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Set;

public class KalkulatorApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // TODO:
        // 1. Load file FXML
        // Hint:
        // FXMLLoader loader = new FXMLLoader(...);
        FXMLLoader loader = new FXMLLoader(KalkulatorApp.class.getResource("Kalkulator.fxml"));
        // 2. Buat Scene dari hasil load
        // Hint:
        // Scene scene = new Scene(loader.load(), width, height);
        Scene scene = new Scene(loader.load(), 320, 220);
        // 3. Set judul window
        // Hint:
        // stage.setTitle("...");
        stage.setTitle("Kalkulator");
        // 4. Set scene ke stage
        stage.setScene(scene);
        // 5. Tampilkan stage
        // Hint:
        // stage.show();
        stage.show();
    }

    public static void main(String[] args) {
        // TODO:
        // Jalankan aplikasi JavaFX
        Application.launch(KalkulatorApp.class, args);
        // Hint:
        // launch();
    }
}