package de.othr.vs.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

// Geschäftsobjekt "Aufgabe" (entspricht der message Task aus der .proto-Datei)
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Task {

    private int id;
    private String description;
    private boolean done;

    // Konstruktor ohne Parameter (wird für XML/JSON-Deserialisierung benötigt)
    public Task() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
