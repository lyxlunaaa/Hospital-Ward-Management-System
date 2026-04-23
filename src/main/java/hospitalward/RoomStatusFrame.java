package hospitalward;

import javax.swing.*;
import java.awt.*;

public class RoomStatusFrame extends JFrame {
    public RoomStatusFrame() {
        setTitle("Room Status");
        setSize(400, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        JTextArea area = new JTextArea();
        area.setEditable(false);

        for (int floor = 1; floor <= 2; floor++) {
            for (int room = 1; room <= 10; room++) {
                int roomNum = floor * 100 + room;
                boolean occupied = PatientManager.isRoomOccupied(roomNum);
                area.append("Room " + roomNum + ": " + (occupied ? "Occupied" : "Available") + "\n");
            }
        }

        add(new JScrollPane(area));
        setVisible(true);
    }
}
