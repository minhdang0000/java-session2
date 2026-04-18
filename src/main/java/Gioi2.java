import java.util.Scanner;

public class Gioi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        System.out.print("a = ");
        a=Integer.parseInt(sc.nextLine());
        System.out.print("b = ");
        b=Integer.parseInt(sc.nextLine());
        System.out.print("c = ");
        c=Integer.parseInt(sc.nextLine());
        if (a > 0 && b > 0 && c > 0 && (a + b > c) && (a + c > b) && (b + c > a)) {
            if (a == b && b == c) {
                System.out.println("Kết quả: Đây là tam giác đều.");
            }
            else if (a == b || a == c || b == c) {
                System.out.println("Kết quả: Đây là tam giác cân.");
            }
            else if ((a * a + b * b == c * c) || (a * a + c * c == b * b) || (b * b + c * c == a * a)) {
                System.out.println("Kết quả: Đây là tam giác vuông.");
            }
            else {
                System.out.println("Kết quả: Đây là tam giác thường.");
            }
        } else {
            System.out.println("Ba cạnh không tạo thành tam giác.");
        }
    }
}
