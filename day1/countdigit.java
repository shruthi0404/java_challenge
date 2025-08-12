import java.util.Scanner;

public class countdigit {
    public static void main(String[] args) {
        int number;
        System.out.println("Enter number:");
        Scanner sc =new Scanner(System.in);
        number = sc.nextInt();
         int count = 0;
         while(number != 0){
         number = number / 10;
         count++;
         }
    
    System.out.println("number of digits:"+ count);
        }
}

