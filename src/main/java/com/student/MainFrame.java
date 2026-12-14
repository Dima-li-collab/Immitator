package com.student;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.List;

import java.io.IOException;
import java.util.Optional;

public class MainFrame implements IObserver {

    Program m = BProgram.build();
    ICpu cpu = BProgram.getCpu();
    Executer exec = BProgram.getExec();
    ProgramDAO dao = new ProgramDAO();
    private SavedProgram currentProgram = null;
    private boolean isLoading = false;


    @FXML
    Label printOutput;

    @FXML
    GridPane allCommands;

    @FXML
    Label regA, regB, regC, regD;

    @FXML
    TextArea memoryArea;

    @FXML
    Label q1Popular, q2MemoryRange, q3FreqList, q4Grouped, q5RegA;

    @FXML
    public void initialize() {
        m.addViewer(this);

        List<SavedProgram> programs = dao.getAll();
        if (!programs.isEmpty()) {
            SavedProgram last = programs.get(programs.size() - 1);
            applyProgramFromDB(last);
        } else {
            currentProgram = new SavedProgram("Программа 1", "");
            dao.save(currentProgram);
            List<SavedProgram> created = dao.getAll();
            if (!created.isEmpty()) {
                currentProgram = created.get(0);
            }
        }

        updateCpuView();
    }


    @FXML
    void addCommand() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Новая инструкция");
        dialog.setHeaderText("Введите команду процессора");
        dialog.setContentText("Команда:");

        Optional<String> result = dialog.showAndWait();
        if (result.isPresent() && !result.get().trim().isEmpty()) {
            try {
                m.add(new Command(result.get()));
            } catch (Exception e) {
                showError("Ошибка добавления: " + e.getMessage());
            }
        }
    }

    @FXML
    void resetProgram() {
        exec.delete();
        updateCpuView();
        event(m);
    }

    @FXML
    void stepProgram() {
        try {
            exec.shag(m);
            updateCpuView();
            event(m);
        } catch (Exception e) {
            showError("Ошибка выполнения: " + e.getMessage());
        }
    }

    @FXML
    void saveProgram() {
        if (m.countCom() == 0) {
            showError("Программа пуста — нечего сохранять");
            return;
        }

        TextInputDialog dialog = new TextInputDialog("Моя программа");
        dialog.setTitle("Сохранить программу");
        dialog.setHeaderText("Введите имя для сохранения");
        dialog.setContentText("Имя:");
        Optional<String> result = dialog.showAndWait();

        if (result.isPresent() && !result.get().trim().isEmpty()) {
            String name = result.get().trim();

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.countCom(); i++) {
                sb.append(m.getCom(i).toString());
                if (i < m.countCom() - 1) {
                    sb.append("\n");
                }
            }

            SavedProgram sp = new SavedProgram(name, sb.toString());
            dao.save(sp);

            List<SavedProgram> all = dao.getAll();
            if (!all.isEmpty()) {
                currentProgram = all.get(all.size() - 1);
            }

            System.out.println("Программа '" + name + "' сохранена в БД");
        }
    }


    @FXML
    void loadProgram() {
        List<SavedProgram> programs = dao.getAll();

        if (programs.isEmpty()) {
            showError("В базе данных нет сохранённых программ");
            return;
        }

        List<String> names = new ArrayList<>();
        for (SavedProgram sp : programs) {
            names.add(sp.getName());
        }

        ChoiceDialog<String> dialog = new ChoiceDialog<>(names.get(0), names);
        dialog.setTitle("Загрузить программу");
        dialog.setHeaderText("Выберите программу для загрузки");
        dialog.setContentText("Программа:");

        Optional<String> result = dialog.showAndWait();

        if (result.isPresent()) {
            String selectedName = result.get();

            SavedProgram sp = null;
            for (SavedProgram p : programs) {
                if (p.getName().equals(selectedName)) {
                    sp = p;
                    break;
                }
            }

            if (sp == null) {
                showError("Программа не найдена");
                return;
            }
            applyProgramFromDB(sp);
            System.out.println("Программа '" + sp.getName() + "' загружена из БД");
        }
    }


    @Override
    public void event(Program p) {
        allCommands.getChildren().clear();

        for (int i = 0; i < p.countCom(); i++) {
            FXMLLoader bobstroitel = new FXMLLoader(MainFrame.class.getResource("ViewCommand.fxml"));
            try {
                AnchorPane res = bobstroitel.load();
                CommandController com_con = bobstroitel.getController();
                com_con.setCommand(p.getCom(i), i, i == exec.getnextComInd());
                allCommands.addRow(i, res);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


        try {
            q1Popular.setText("Самая частая: " + p.BiggerPopularInst());
            q2MemoryRange.setText("Диапазон памяти: " + p.MemoryDiapazon());
            q3FreqList.setText("По частоте: " + p.OftenCommandSort());
            q4Grouped.setText("Группировка: " + p.InstructionAndAllObjects());
            q5RegA.setText("С регистром A: " + p.AllCommandDoSomethihgWithRegister());
        } catch (Exception e) {
            q1Popular.setText("Ошибка анализа: " + e.getMessage());
        }
        if (!isLoading && currentProgram != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < p.countCom(); i++) {
                sb.append(p.getCom(i).toString());
                if (i < p.countCom() - 1) {
                    sb.append("\n");
                }
            }
            currentProgram.setCommandsText(sb.toString());
            dao.saveOrUpdate(currentProgram);
        }
    }

    private void updateCpuView() {
        regA.setText("A: " + cpu.getReg("a"));
        regB.setText("B: " + cpu.getReg("b"));
        regC.setText("C: " + cpu.getReg("c"));
        regD.setText("D: " + cpu.getReg("d"));

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1024; i++) {
            sb.append(i + 1).append(":").append(cpu.getMem(i)).append("   ");
            if ((i + 1) % 8 == 0) {
                sb.append("\n");
            }
        }
        memoryArea.setText(sb.toString());
        String out = cpu.getlast_print();
        printOutput.setText(out.isEmpty() ? "вывод print: " : "вывод print: " + out);
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    private void applyProgramFromDB(SavedProgram sp) {
        isLoading = true;
        try {
            currentProgram = sp;
            while (m.countCom() > 0) {
                m.remove_Com(0);
            }
            if (sp.getCommandsText() != null && !sp.getCommandsText().isEmpty()) {
                String[] lines = sp.getCommandsText().split("\n");
                for (String line : lines) {
                    if (!line.trim().isEmpty()) {
                        try {
                            m.add(new Command(line));
                        } catch (Exception e) {
                            System.out.println("Пропущена битая команда из БД: " + line);
                        }
                    }
                }
            }
        } finally {
            isLoading = false;
        }
        event(m);
    }
}
