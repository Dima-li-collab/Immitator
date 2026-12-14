package com.student;

import jakarta.persistence.*;

@Entity
@Table(name = "saved_programs")
public class SavedProgram {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "program_name", nullable = false)
    private String name;

    @Column(name = "commands_text", columnDefinition = "TEXT")
    private String commandsText;

    public SavedProgram() {}

    public SavedProgram(String name, String commandsText) {
        this.name = name;
        this.commandsText = commandsText;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCommandsText() {
        return commandsText;
    }

    public void setCommandsText(String commandsText) {
        this.commandsText = commandsText;
    }

    @Override
    public String toString() {
        return "SavedProgram{id=" + id + ", name='" + name + "'}";
    }
}
