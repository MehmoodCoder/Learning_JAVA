// Student ID: 2026-702

public class DanglingElseDemo {
    public static void main(String[] args) {
        int x = 4, y = 9;

        System.out.println("Student ID: 2026-702 | x=" + x + ", y=" + y);

        System.out.print("Original nested output: ");
        if (x > 5)
            if (y > 5)
                System.out.println("A");
            else
                System.out.println("B");
        System.out.println("(end)");

        System.out.print("Braced alternate output: ");
        if (x > 5) {
            if (y > 5) {
                System.out.println("A");
            }
        } else {
            System.out.println("B");
        }
    }
}