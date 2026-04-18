import java.util.Scanner;

public class Gioi1 {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        n = Integer.parseInt(sc.nextLine());
        int number = Math.abs(n);
        int sum = 0;
        while(number>0){
            int digit = number % 10;
            sum += digit;
            number = number / 10;
        }
        if(n == 0){
            sum=0;
        }
        System.out.println("Tổng các chữ số là: " + sum);
    }
}
