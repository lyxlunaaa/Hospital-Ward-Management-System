package hospitalward;

import javax.swing.*;

public class DoctorNoteFrame extends JFrame {
    public DoctorNoteFrame(Patient p) {
        setTitle("Doctor Notes - Room " + p.roomNumber);
        setSize(600, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTextArea notes = new JTextArea(p.doctorNotes);
        JButton save = new JButton("Save Notes");
        add(new JScrollPane(notes), "Center");
        add(save, "South");
        setVisible(true);

        save.addActionListener(e -> {
            p.doctorNotes = notes.getText();
            dispose();
        });
    }
}