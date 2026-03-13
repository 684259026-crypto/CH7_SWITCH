import java.util.Scanner;

public class currency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double resultThaibaht;

        IO.print("input you money");
        int money = input.nextInt();

        IO.print("input Country to Exchage Japan(Type j) or Vietnam(Type v to thai(baht)");
        String country = input.next();

        //IO.print(money);
        //IO.print(country);

        final double RATE_VIETNAM = 0.0010;
        final double RATE_JAPAN = 0.20;

        if(country.equals("j")){
            resultThaibaht = money * RATE_JAPAN;
            IO.print(money+ "JPY"+ resultThaibaht+ "baht");

        }else if(country.equals("v")){
            resultThaibaht = money * RATE_VIETNAM;

        }else {
            IO.print("you enter incorect coutry");
        }
    }
}