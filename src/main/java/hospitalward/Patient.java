package hospitalward;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Patient {
    String name, ward, assignedDoctor, doctorNotes, complication;
    int age, floor, roomNumber;
    ArrayList<String> timeLog = new ArrayList<>();

    public Patient(String n, int a, String w, int f, int r, String d, String note, String comp) {
        name = n; age = a; ward = w; floor = f; roomNumber = r;
        assignedDoctor = d; doctorNotes = note; complication = comp;
        logDoctorTimeIn();
    }

    public void logDoctorTimeIn() {
        timeLog.add(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }

    public String details() {
        return String.format("Name: %s \nAge: %d \nRoom: %d \nWard: %s \nDoctor: %s\nNotes: %s \nComplication: %s \nLog: %s ",
                name, age, roomNumber, ward, assignedDoctor, doctorNotes, complication, timeLog.toString());
        
    }
}
