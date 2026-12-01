package util;

public class Validasi {
    public static boolean tidakKosong(String s) {
        return s != null && !s.trim().isEmpty();
    }

    public static boolean nomorHpValid(String s) {
        return s != null && s.matches("[0-9]{10,15}");
    }

    public static boolean nominalValid(String s) {
        try {
            return Double.parseDouble(s) > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
