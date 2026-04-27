public class MainKomputer {
    public static void main(String[] args) {
        Mac mac = new Mac(
            "Apple MacBook Air", 3, 16,
            "Apple M2", "Li-Ion 52.6Wh", "Touch ID + Face Recognition");
        mac.tampilMac();

        System.out.println();

        Windows win = new Windows(
            "ASUS VivoBook", 2, 8,
            "Intel Core i5", "Li-Ion 42Wh", "Windows Hello");
        win.tampilWindows();

        System.out.println();

        Pc pc = new Pc(
            "Lenovo IdeaCentre", 4, 32,
            "Intel Core i7", 27);
        pc.tampilPc();
    }
}
