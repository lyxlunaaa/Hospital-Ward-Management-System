package hospitalward;

import java.util.*;

public class PatientManager {
    static ArrayList<Patient> patients = new ArrayList<>();

    public static void addPatient(Patient p) {
        patients.add(p);
    }

    public static void deletePatient(int room) {
        patients.removeIf(p -> p.roomNumber == room);
    }

    public static boolean isRoomOccupied(int room) {
        return patients.stream().anyMatch(p -> p.roomNumber == room);
    }

    public static List<Patient> getPatientsByDoctor(String doctor) {
        List<Patient> list = new ArrayList<>();
        for (Patient p : patients) if (p.assignedDoctor.equals(doctor)) list.add(p);
        return list;
    }

    public static Patient getPatientByRoom(int room) {
        return patients.stream().filter(p -> p.roomNumber == room).findFirst().orElse(null);
    }
    public static List<Patient> searchPatientsByName(String name) {
    List<Patient> result = new ArrayList<>();
    for (Patient p : patients) {
        if (p.name.toLowerCase().contains(name)) result.add(p);
    }
    return result;
}
}