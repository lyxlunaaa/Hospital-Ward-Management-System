package hospitalward;

import java.util.*;

public class UserManager {
    static String[] doctorPasswords = {"6969", "7878", "5656"};
    static String[] doctors = {"Dr. Shoodie", "Dr. Kingga", "Dr. Loolie"};
    static String[] adminPasswords = {"20241002789", "admin123", "wardaccess"};

    public static boolean isAdmin(String code) {
        return Arrays.asList(adminPasswords).contains(code);
    }

    public static boolean isDoctor(String code) {
        return Arrays.asList(doctorPasswords).contains(code);
    }

    public static String getDoctorName(String code) {
        int index = Arrays.asList(doctorPasswords).indexOf(code);
        return doctors[index];
    }
}
