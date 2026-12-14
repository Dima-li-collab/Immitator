package com.student;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainFX extends Application {
    @Override
    public void start(Stage stage) throws IOException {// ожидание: 20 25 0 45

        Program prog = BProgram.build();
        ICpu cpu = BProgram.getCpu();
        cpu.register("inc", new IncCommand());

        FXMLLoader fxmlLoader = new FXMLLoader(MainFX.class.getResource("MainFrame.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 700);


        stage.setTitle("Эмулятор процесора");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
