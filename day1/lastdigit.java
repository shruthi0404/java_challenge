import java.util.Scanner;

public class lastdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        int LastDigit = num%10;
        System.out.println("LastDigit is "+ LastDigit);

    }
}
