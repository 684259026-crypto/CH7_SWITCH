
import com.npru.se.Hello;
import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please Enter Number");
        int number = sc.nextInt();

        System.out.println("you input number");
        sc.close();

        Hello greet = new Hello();
        greet.greeting();
        greet.greetingThailand();
        greet.greetingVietnam();
        greet.greetingLao();
        String resultJapan = greet.greetingJapan();
        System.out.println(resultJapan);
    }
}
