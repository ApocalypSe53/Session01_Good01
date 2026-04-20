import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        System.out.println("Bài tập tính diện tích hình tròn");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập vào bán kính hình tròn: ");
        double radius = scanner.nextDouble();

        double area = Math.PI * radius * radius;

        System.out.println("\nKết quả");
        System.out.println("Bán kính: " + radius);
        System.out.printf("Diện tích hình tròn là: %.2f", area);

        scanner.close();
    }
}