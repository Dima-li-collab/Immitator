package com.student;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class CommandController {

    @FXML
    AnchorPane kartochka_commandi;

    @FXML
    Label text_commandi;

    Program m = BProgram.build();
    Command c;
    int index;

    public void setCommand(Command c, int index, boolean isCurrent) {
        this.c = c;
        this.index = index;
        text_commandi.setText(c.toString());

        if (isCurrent) {
            kartochka_commandi.setStyle("-fx-border-color: red; -fx-border-width: 2; -fx-background-color: #ffcccc;");
        } else {
            kartochka_commandi.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        }
    }

    @FXML
    void removeCommand() {
        m.remove_Com(index);
    }

    @FXML
    void moveUp() {
        m.Up(index);
    }

    @FXML
    void moveDown() {
        m.Vniz(index);
    }
}
